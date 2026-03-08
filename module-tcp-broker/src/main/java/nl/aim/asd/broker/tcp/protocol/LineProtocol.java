package nl.aim.asd.broker.tcp.protocol;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LineProtocol {
    private LineProtocol() {
    }

    public static List<Integer> parseIntegerList(String csv) {
        if (csv == null || csv.trim().isEmpty()) {
            return new ArrayList<Integer>();
        }

        String[] parts = csv.split(",");
        List<Integer> values = new ArrayList<Integer>(parts.length);
        for (String part : parts) {
            values.add(Integer.parseInt(part.trim()));
        }
        return values;
    }

    public static String formatIntegerList(List<Integer> values) {
        if (values == null || values.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(values.get(i));
        }
        return sb.toString();
    }

    public static List<Integer> sortedCopy(List<Integer> input) {
        List<Integer> copy = new ArrayList<Integer>(input);
        Collections.sort(copy);
        return copy;
    }
}
