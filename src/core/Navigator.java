package core;

import strategy.RouteStrategy;

/**
 * Context: keeps a reference to the current strategy and delegates route building to it.
 */
public class Navigator {
    private RouteStrategy strategy;

    public Navigator(RouteStrategy initialStrategy) {
        this.strategy = initialStrategy;
    }

    public void setStrategy(RouteStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("Strategy must not be null");
        this.strategy = strategy;
    }

    public String buildRoute(GeoPoint from, GeoPoint to) {
        return strategy.buildRoute(from, to);
    }
}
