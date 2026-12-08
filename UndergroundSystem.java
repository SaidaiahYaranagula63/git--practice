import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {

    class CheckInInfo {
        String station;
        int time;

        CheckInInfo(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }

    class RouteInfo {
        int totalTime;
        int totalTrips;

        RouteInfo(int totalTime, int totalTrips) {
            this.totalTime = totalTime;
            this.totalTrips = totalTrips;
        }
    }

    Map<Integer, CheckInInfo> checkIns = new HashMap<>();
    Map<String, RouteInfo> routes = new HashMap<>();

    public UndergroundSystem() {
        
    }
    
    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckInInfo(stationName, t));
    }
    
    public void checkOut(int id, String stationName, int t) {
        CheckInInfo info = checkIns.get(id);

        String route = info.station + "->" + stationName;
        int duration = t - info.time;

        if (routes.containsKey(route)) {
            RouteInfo r = routes.get(route);
            r.totalTime += duration;
            r.totalTrips++;
        } else {
            routes.put(route, new RouteInfo(duration, 1));
        }

        checkIns.remove(id);
    }
    
    public double getAverageTime(String startStation, String endStation) {
        String route = startStation + "->" + endStation;
        RouteInfo r = routes.get(route);

        return (double) r.totalTime / r.totalTrips;
    }
}
