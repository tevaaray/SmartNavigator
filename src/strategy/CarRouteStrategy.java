package strategy;

import core.GeoPoint;

/**
 * Concrete Strategy: builds a car route.
 */
public class CarRouteStrategy implements RouteStrategy {

    @Override
    public String buildRoute(GeoPoint from, GeoPoint to) {
        StringBuilder sb = new StringBuilder();
        sb.append("🚗 Car Route:\n");
        sb.append("  • Start from ").append(from.name()).append(" and enter highway A2.\n");
        sb.append("  • Keep right to avoid traffic near junction #5.\n");
        sb.append("  • Toll road section: +400₸.\n");
        sb.append("  • Exit towards destination ").append(to.name()).append(".\n");
        sb.append("~ Estimated time: 18 min, distance: 12.4 km\n");
        return sb.toString();
    }
}
