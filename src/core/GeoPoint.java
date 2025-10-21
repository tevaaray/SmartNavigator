package core;

/**
 * Simple value object representing a point on the map.
 * Immutable for safety and clean design.
 */
public final class GeoPoint {
    private final double lat;
    private final double lon;
    private final String name;

    public GeoPoint(double lat, double lon, String name) {
        this.lat = lat;
        this.lon = lon;
        this.name = name;
    }

    public double lat() { return lat; }
    public double lon() { return lon; }
    public String name() { return name; }

    @Override
    public String toString() {
        return name + " (" + lat + ", " + lon + ")";
    }
}
