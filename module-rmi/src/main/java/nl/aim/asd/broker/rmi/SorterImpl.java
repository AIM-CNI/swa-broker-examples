package nl.aim.asd.broker.rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Arrays;

public class SorterImpl extends UnicastRemoteObject implements Sorter {
    protected SorterImpl() throws RemoteException {
    }

    public Integer[] sort(Integer[] dataToSort) throws RemoteException {
        Arrays.sort(dataToSort);
        return dataToSort;
    }
}
