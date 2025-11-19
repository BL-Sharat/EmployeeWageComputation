package geometry;

public class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // Compare two points
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;               // same object
        if (!(obj instanceof Point)) return false; // not a Point
        Point other = (Point) obj;
        return this.x == other.x && this.y == other.y; // compare coordinates
    }
}
