package nl.aim.asd.broker.rmi;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class SorterProvider {
    public static void main(String[] args) {
        try {
            Sorter sorter = new SorterImpl();
            LocateRegistry.createRegistry(1099).bind("sorter", sorter);
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (AlreadyBoundException e) {
            e.printStackTrace();
        }
    }
}
