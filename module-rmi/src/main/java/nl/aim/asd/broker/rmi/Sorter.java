package nl.aim.asd.broker.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Sorter extends Remote {
    Integer[] sort(Integer[] dataToSort) throws RemoteException;
}
