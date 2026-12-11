import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {
    // Maps passenger ID -> "stationName,time"
    private Map<Integer, String> checkInMap;
    // Maps "startStation->endStation" -> [totalTime, tripCount]
    private Map<String, int[]> routeStats;

    public UndergroundSystem() {
        checkInMap = new HashMap<>();
        routeStats = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        checkInMap.put(id, stationName + "," + t);
    }

    public void checkOut(int id, String stationName, int t) {
        String[] checkInData = checkInMap.remove(id).split(",");
        String startStation = checkInData[0];
        int startTime = Integer.parseInt(checkInData[1]);

        String routeKey = startStation + "->" + stationName;
        int[] stats = routeStats.getOrDefault(routeKey, new int[2]);
        stats[0] += (t - startTime);
        stats[1] += 1;
        routeStats.put(routeKey, stats);
    }

    public double getAverageTime(String startStation, String endStation) {
        int[] stats = routeStats.get(startStation + "->" + endStation);
        return (double) stats[0] / stats[1];
    }
}
