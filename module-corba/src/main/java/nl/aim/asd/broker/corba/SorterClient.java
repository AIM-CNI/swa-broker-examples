package nl.aim.asd.broker.corba;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Random;

public class SorterClient {
    public static void main(String args[]) throws Exception {
        Sorter sorter;
        org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args, null);
        BufferedReader reader = new BufferedReader(new FileReader(args[0]));
        sorter = SorterHelper.narrow(orb.string_to_object(reader.readLine()));
        int[] sorted = sorter.sort(new Random().ints(1000).toArray());
        for (int i : sorted) {
            System.out.println(i);
        }
    }
}
