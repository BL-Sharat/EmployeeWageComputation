package geometry;

import java.util.Locale;

public class LineComparisonMain {

    public static void main(String[] args) {
        System.out.println("Welcome to Line Comparison Computation Program");

        // Example points and lines
        Point a = new Point(0, 0);
        Point b = new Point(3, 4);   // length = 5.0
        Line line1 = new Line(a, b);

        Point c = new Point(1, 1);
        Point d = new Point(4, 5);   // length = 5.0
        Line line2 = new Line(c, d);

        System.out.printf(Locale.US, "Line1: %s, length = %.6f%n", line1, line1.length());
        System.out.printf(Locale.US, "Line2: %s, length = %.6f%n", line2, line2.length());

        // UC1: equals()
        System.out.println("UC1 - equals(): Line1 equals Line2? " + line1.equals(line2));

        // UC2: compareTo()
        int cmp = line1.compareTo(line2);
        String cmpResult = (cmp == 0) ? "equal" : (cmp > 0 ? "greater" : "smaller");
        System.out.println("UC2 - compareTo(): Line1 is " + cmpResult + " than Line2");

        // UC3: show compareTo results numerically
        System.out.println("UC3 - Compare result (int): " + cmp);
    }
}
