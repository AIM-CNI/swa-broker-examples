package nl.aim.asd.broker.rmi;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class SorterClient {
    public static void main(String[] args) {
        try {
            Sorter sorter = (Sorter) LocateRegistry.getRegistry(1099).lookup("sorter");
            Integer[] sorterStuff = sorter.sort(new Integer[]{ 45,12,3,1,10,-1,0,99});
            for (Integer i:sorterStuff
                 ) {
                System.out.println(i);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (NotBoundException e) {
            e.printStackTrace();
        }
    }
}
