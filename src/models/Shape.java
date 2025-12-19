package models;
import java.util.ArrayList;
public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points;

    public Shape() {
        points = new ArrayList<>();
    }

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimetr = 0;
        int n = points.size();
        if (n < 2) {
            return 0;
        }
        for (int i = 0; i < n - 1; i++) {
            perimetr += points.get(i).distance(points.get(i + 1));
        }
        perimetr += points.get(n - 1).distance(points.get(0));
        return perimetr;

    }

    // getAverageSide()
    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongestSide() {
        int n = points.size();

        if (points.size() < 2) {
            return 0;
        }
        double max = 0;
        for (int i = 0; i < n - 1; i++) {
            double distance = points.get(i).distance(points.get(i + 1));
            if (distance > max) {
                max = distance;
            }
        }
        double lastDistance = points.get(n - 1).distance(points.get(0));
        if (lastDistance > max) {
            max = lastDistance;
        }
        return max;
    }
}