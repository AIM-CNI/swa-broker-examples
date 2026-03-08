package nl.aim.asd.broker.tcp.sorter;

import nl.aim.asd.broker.tcp.protocol.LineProtocol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class SorterSkeleton implements Sorter {

    public static final int DEFAULT_PORT = 7000;

    private final Sorter delegate;
    private final int port;

    public SorterSkeleton(Sorter delegate, int port) {
        this.delegate = delegate;
        this.port = port;
    }

    @Override
    public List<Integer> sort(List<Integer> dataToSort) {
        return delegate.sort(dataToSort);
    }

    public void start() throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Sorter skeleton listening on port " + port);
            while (true) {
                final Socket client = serverSocket.accept();
                Thread worker = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        handleClient(client);
                    }
                });
                worker.setDaemon(true);
                worker.start();
            }
        }
    }

    private void handleClient(Socket client) {
        try (Socket socket = client;
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {

            String line = reader.readLine();
            if (line == null || line.trim().isEmpty()) {
                writer.write("ERROR|empty request\n");
                writer.flush();
                return;
            }

            String[] parts = line.split("\\|", -1);
            if (parts.length == 2 && "SORT".equals(parts[0])) {
                List<Integer> input = LineProtocol.parseIntegerList(parts[1]);
                List<Integer> sorted = sort(input);
                writer.write("RESULT|" + LineProtocol.formatIntegerList(sorted) + "\n");
            } else {
                writer.write("ERROR|unknown command\n");
            }
            writer.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
