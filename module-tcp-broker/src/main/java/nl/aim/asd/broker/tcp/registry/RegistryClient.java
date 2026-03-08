package nl.aim.asd.broker.tcp.registry;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class RegistryClient {
    private final String host;
    private final int port;

    public RegistryClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void register(String service, String serviceHost, int servicePort) throws Exception {
        String response = send("REGISTER|" + service + "|" + serviceHost + "|" + servicePort);
        if (!"OK".equals(response)) {
            throw new IllegalStateException("register failed: " + response);
        }
    }

    public ServiceEndpoint lookup(String service) throws Exception {
        String response = send("LOOKUP|" + service);
        if ("NOT_FOUND".equals(response)) {
            return null;
        }

        String[] parts = response.split("\\|", -1);
        if (parts.length == 3 && "FOUND".equals(parts[0])) {
            return new ServiceEndpoint(parts[1], Integer.parseInt(parts[2]));
        }
        throw new IllegalStateException("lookup failed: " + response);
    }

    private String send(String line) throws Exception {
        try (Socket socket = new Socket(host, port);
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
            writer.write(line + "\n");
            writer.flush();
            return reader.readLine();
        }
    }
}
