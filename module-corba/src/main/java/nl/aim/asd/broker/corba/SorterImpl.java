package nl.aim.asd.broker.corba;

import java.util.Arrays;

public class SorterImpl extends SorterPOA {
    @Override
    public int[] sort(int[] dataToSort) {
        Arrays.sort(dataToSort);
        return dataToSort;
    }
}
