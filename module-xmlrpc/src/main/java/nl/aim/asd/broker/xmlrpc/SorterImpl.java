package nl.aim.asd.broker.xmlrpc;

import java.util.Arrays;

public class SorterImpl {
    public Object[] sort(Object[] dataToSort) {
        Arrays.sort(dataToSort);
        return dataToSort;
    }
}
