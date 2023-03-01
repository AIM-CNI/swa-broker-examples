package nl.aim.asd.broker.grpc;

import io.grpc.Channel;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;
import nl.aim.asd.broker.grpc.api.SortRequest;
import nl.aim.asd.broker.grpc.api.SortResponse;
import nl.aim.asd.broker.grpc.api.SorterServiceGrpc;

import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class SorterClient {
    private static final Logger logger = Logger.getLogger(SorterClient.class.getName());

    private final SorterServiceGrpc.SorterServiceBlockingStub blockingStub;

    public SorterClient(Channel channel) {
        blockingStub = SorterServiceGrpc.newBlockingStub(channel);
    }

    public void sort(List<Integer> numbers) {
        logger.info("Will try to sort an amount of " + numbers.size() + " ...");
        SortRequest request = SortRequest.newBuilder().addAllNumber(numbers).build();
        SortResponse response;
        try {
            response = blockingStub.sort(request);
        } catch (StatusRuntimeException e) {
            logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
            return;
        }
        for(Integer i:response.getNumberList()) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) throws Exception {
        String user = "world";
        String target = "localhost:50051";
        // Allow passing in the user and target strings as command line arguments
        if (args.length > 0) {
            if ("--help".equals(args[0])) {
                System.err.println("Usage: [name [target]]");
                System.err.println("");
                System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
                System.err.println("  target  The server to connect to. Defaults to " + target);
                System.exit(1);
            }
            user = args[0];
        }
        if (args.length > 1) {
            target = args[1];
        }

        // Create a communication channel to the server, known as a Channel. Channels are thread-safe
        // and reusable. It is common to create channels at the beginning of your application and reuse
        // them until the application shuts down.
        ManagedChannel channel = ManagedChannelBuilder.forTarget(target)
                // Channels are secure by default (via SSL/TLS). For the example we disable TLS to avoid
                // needing certificates.
                .usePlaintext()
                .build();
        try {
            SorterClient client = new SorterClient(channel);
            client.sort(new Random().ints(1000).mapToObj( i -> i).collect(Collectors.toList()));
        } finally {
            // ManagedChannels use resources like threads and TCP connections. To prevent leaking these
            // resources the channel should be shut down when it will no longer be used. If it may be used
            // again leave it running.
            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
        }
    }
}
