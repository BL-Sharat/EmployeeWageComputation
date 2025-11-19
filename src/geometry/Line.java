package geometry;

public class Line implements Comparable<Line> {
    private final Point start;
    private final Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // Calculate line length
    public double length() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return Math.sqrt(dx*dx + dy*dy);
    }

    // Check equality of two lines (start & end points, both ways)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Line)) return false;
        Line other = (Line) obj;
        return (this.start.equals(other.start) && this.end.equals(other.end)) ||
               (this.start.equals(other.end) && this.end.equals(other.start));
    }

    // Compare lines based on length
    @Override
    public int compareTo(Line other) {
        return Double.compare(this.length(), other.length());
    }

    @Override
    public String toString() {
        return "[" + start + " to " + end + "]";
    }
}
