package nl.aim.asd.broker.rmi;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SorterClient {

    public static final int SIZE_OF_LIST_TO_SORT = 1000;

    public static void main(String[] args) {
        try {
            Sorter sorter = (Sorter) LocateRegistry.getRegistry(1099).lookup("sorter");
            Integer[] input = new Integer[SIZE_OF_LIST_TO_SORT];
            new Random().ints(SIZE_OF_LIST_TO_SORT).boxed().collect(Collectors.toList()).toArray(input);

            Integer[] sorterStuff = sorter.sort(input);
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
