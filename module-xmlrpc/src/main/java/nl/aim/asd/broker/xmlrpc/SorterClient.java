package nl.aim.asd.broker.xmlrpc;

import org.apache.xmlrpc.client.XmlRpcClient;
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl;
import org.apache.xmlrpc.client.XmlRpcCommonsTransportFactory;

import java.net.URL;

public class SorterClient {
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
        Object[] params = new Object[] { new Integer[]{5, 4, 3, 2, 1} };
        Object[] result = (Object[]) client.execute("Sorter.sort", params);
        for (Object o : result) {
            System.out.println(o);
        }
    }
}
