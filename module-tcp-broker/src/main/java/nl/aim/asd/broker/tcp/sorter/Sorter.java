package nl.aim.asd.broker.tcp.sorter;

import java.util.List;

public interface Sorter {
    List<Integer> sort(List<Integer> dataToSort);
}
