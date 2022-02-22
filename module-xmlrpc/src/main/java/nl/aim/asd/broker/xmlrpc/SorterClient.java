package nl.aim.asd.broker.xmlrpc;

import org.apache.xmlrpc.client.XmlRpcClient;
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl;
import org.apache.xmlrpc.client.XmlRpcCommonsTransportFactory;

import java.net.URL;
import java.util.Random;
import java.util.stream.Collectors;

public class SorterClient {
    private static final int SIZE_OF_LIST_TO_SORT = 1000;

    public static void main(String[] args) throws Exception {
        // create configuration
        XmlRpcClientConfigImpl config = new XmlRpcClientConfigImpl();
        config.setServerURL(new URL("http://127.0.0.1:8080/xmlrpc"));
        config.setEnabledForExtensions(true);
        config.setConnectionTimeout(60 * 1000);
        config.setReplyTimeout(60 * 1000);

        XmlRpcClient client = new XmlRpcClient();

        client.setTransportFactory(
                new XmlRpcCommonsTransportFactory(client));
        client.setConfig(config);

        // make the a regular call
        Integer[] input = new Integer[SIZE_OF_LIST_TO_SORT];
        new Random().ints(SIZE_OF_LIST_TO_SORT).boxed().collect(Collectors.toList()).toArray(input);

        Object[] params = new Object[] { input };
        Object[] result = (Object[]) client.execute("Sorter.sort", params);
        for (Object o : result) {
            System.out.println(o);
        }
    }
}
