package strategy;

import core.GeoPoint;

/**
 * Concrete Strategy: builds a safe bicycle route.
 */
public class BikeRouteStrategy implements RouteStrategy {

    @Override
    public String buildRoute(GeoPoint from, GeoPoint to) {
        StringBuilder sb = new StringBuilder();
        sb.append("🚲 Bike Route:\n");
        sb.append("  • Start on the riverside bike lane near ").append(from.name()).append(".\n");
        sb.append("  • Ride through the park, bypassing the construction zone.\n");
        sb.append("  • Continue on Green Street bike lane to ").append(to.name()).append(".\n");
        sb.append("~ Estimated time: 25 min, distance: 7.3 km\n");
        return sb.toString();
    }
}
