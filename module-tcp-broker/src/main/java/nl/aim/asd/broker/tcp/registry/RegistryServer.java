package nl.aim.asd.broker.tcp.registry;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RegistryServer {

    public static final int DEFAULT_PORT = 6000;

    private final int port;
    private final Map<String, ServiceEndpoint> services = new ConcurrentHashMap<String, ServiceEndpoint>();

    public RegistryServer(int port) {
        this.port = port;
    }

    public void start() throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Registry listening on port " + port);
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
            String command = parts[0];

            if ("REGISTER".equals(command) && parts.length == 4) {
                String service = parts[1];
                String host = parts[2];
                int servicePort = Integer.parseInt(parts[3]);
                services.put(service, new ServiceEndpoint(host, servicePort));
                writer.write("OK\n");
            } else if ("LOOKUP".equals(command) && parts.length == 2) {
                String service = parts[1];
                ServiceEndpoint endpoint = services.get(service);
                if (endpoint == null) {
                    writer.write("NOT_FOUND\n");
                } else {
                    writer.write("FOUND|" + endpoint.getHost() + "|" + endpoint.getPort() + "\n");
                }
            } else {
                writer.write("ERROR|unknown command\n");
            }
            writer.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        int port = DEFAULT_PORT;
        if (args.length == 1) {
            port = Integer.parseInt(args[0]);
        }
        new RegistryServer(port).start();
    }
}
