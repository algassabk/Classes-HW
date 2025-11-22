import java.util.*;

public class MBTA {
    private static final Map<String, List<String>> subwayLines = new HashMap<>();

    static {
        subwayLines.put("Red", Arrays.asList(
                "South Station", "Park Street", "Kendall", "Central",
                "Harvard", "Porter", "Davis", "Alewife"));
        subwayLines.put("Green", Arrays.asList(
                "Government Center", "Park Street", "Boylston", "Arlington",
                "Copley", "Hynes", "Kenmore"));
        subwayLines.put("Orange", Arrays.asList(
                "North Station", "Haymarket", "Park Street", "State",
                "Downtown Crossing", "Chinatown", "Back Bay", "Forest Hills"));
    }

    public static void main(String[] args) {
        stopsBetweenStations("Red", "South Station", "Green", "Copley");
        System.out.println();
        stopsBetweenStations("Red", "Alewife", "Red", "South Station");
    }

    public static int stopsBetweenStations(String startLine, String startStation, String endLine, String endStation) {
        List<String> startLineStops = subwayLines.get(startLine);
        List<String> endLineStops = subwayLines.get(endLine);

        System.out.println("Rider boards the train at " + startLine + " Line and " + startStation + ".");

        if (startLine.equals(endLine)) {
            int startIndex = startLineStops.indexOf(startStation);
            int endIndex = endLineStops.indexOf(endStation);
            int stops = Math.abs(startIndex - endIndex);

            printStops(startLineStops, startIndex, endIndex, startLine);
            System.out.println("Rider exits the train at " + startLine + " Line and " + endStation + ".");
            System.out.println("Total stops: " + stops);
            return stops;
        }

        int startToTransfer = Math.abs(startLineStops.indexOf(startStation) - startLineStops.indexOf("Park Street"));
        int transferToEnd = Math.abs(endLineStops.indexOf(endStation) - endLineStops.indexOf("Park Street"));
        int totalStops = startToTransfer + transferToEnd;

        printStops(startLineStops, startLineStops.indexOf(startStation), startLineStops.indexOf("Park Street"), startLine);
        System.out.println("Rider transfers from " + startLine + " Line to " + endLine + " Line at Park Street.");
        printStops(endLineStops, endLineStops.indexOf("Park Street"), endLineStops.indexOf(endStation), endLine);
        System.out.println("Rider exits the train at " + endLine + " Line and " + endStation + ".");
        System.out.println("Total stops: " + totalStops);

        return totalStops;
    }

    private static void printStops(List<String> stops, int start, int end, String line) {
        if (start < end) {
            for (int i = start + 1; i <= end; i++) {
                System.out.println("Rider arrives at " + line + " Line and " + stops.get(i) + ".");
            }
        } else {
            for (int i = start - 1; i >= end; i--) {
                System.out.println("Rider arrives at " + line + " Line and " + stops.get(i) + ".");
            }
        }
    }
}
