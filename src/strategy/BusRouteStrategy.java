package strategy;

import core.GeoPoint;

/**
 * Concrete Strategy: builds a public bus route.
 */
public class BusRouteStrategy implements RouteStrategy {

    @Override
    public String buildRoute(GeoPoint from, GeoPoint to) {
        StringBuilder sb = new StringBuilder();
        sb.append("🚌 Bus Route:\n");
        sb.append("  • Walk to the nearest stop \"").append(from.name()).append("\" (350 m).\n");
        sb.append("  • Take bus #12 to 'Central Station' (5 stops).\n");
        sb.append("  • Transfer to bus #23 to reach \"").append(to.name()).append("\" (3 stops).\n");
        sb.append("~ Estimated time: 32 min, distance: 8.1 km, cost: ~150₸\n");
        return sb.toString();
    }
}
