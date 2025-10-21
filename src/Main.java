import core.GeoPoint;
import core.Navigator;
import strategy.BikeRouteStrategy;
import strategy.BusRouteStrategy;
import strategy.CarRouteStrategy;

/**
 * Client: selects strategies and demonstrates dynamic switching at runtime.
 */
public class Main {
    public static void main(String[] args) {
        GeoPoint home = new GeoPoint(51.128, 71.430, "Home");
        GeoPoint university = new GeoPoint(51.090, 71.418, "University");

        // 1. Start with car
        Navigator navigator = new Navigator(new CarRouteStrategy());
        System.out.println(navigator.buildRoute(home, university));

        // 2. Switch to bus
        navigator.setStrategy(new BusRouteStrategy());
        System.out.println(navigator.buildRoute(home, university));

        // 3. Switch to bike
        navigator.setStrategy(new BikeRouteStrategy());
        System.out.println(navigator.buildRoute(home, university));
    }
}
