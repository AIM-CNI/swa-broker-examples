package nl.aim.asd.broker.tcp.sorter;

import nl.aim.asd.broker.tcp.registry.RegistryClient;

public class SorterProvider {

    public static final String SERVICE_NAME = "sorter";

    public static void main(String[] args) throws Exception {
        String registryHost = "127.0.0.1";
        int registryPort = 6000;
        int sorterPort = 7000;
        String sorterHost = "127.0.0.1";

        if (args.length == 4) {
            registryHost = args[0];
            registryPort = Integer.parseInt(args[1]);
            sorterHost = args[2];
            sorterPort = Integer.parseInt(args[3]);
        }

        RegistryClient registryClient = new RegistryClient(registryHost, registryPort);
        registryClient.register(SERVICE_NAME, sorterHost, sorterPort);
        System.out.println("Registered service '" + SERVICE_NAME + "' at " + sorterHost + ":" + sorterPort);

        SorterSkeleton skeleton = new SorterSkeleton(new SorterImpl(), sorterPort);
        skeleton.start();
    }
}
