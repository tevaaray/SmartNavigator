package strategy;

import core.GeoPoint;

/**
 * Strategy interface: declares a common method for all route algorithms.
 */
public interface RouteStrategy {
    /**
     * Builds a route description between two locations.
     * @param from starting point
     * @param to destination point
     * @return human-readable route description
     */
    String buildRoute(GeoPoint from, GeoPoint to);
}
