package nl.aim.asd.broker.tcp.sorter;

import nl.aim.asd.broker.tcp.protocol.LineProtocol;

import java.util.List;

public class SorterImpl implements Sorter {
    @Override
    public List<Integer> sort(List<Integer> dataToSort) {
        return LineProtocol.sortedCopy(dataToSort);
    }
}
