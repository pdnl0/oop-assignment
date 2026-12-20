package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p) {
        points.add(p);
    }

    // side i goes from point i to the next point (last wraps to first)
    private double sideLength(int i) {
        return points.get(i).distance(points.get((i + 1) % points.size()));
    }

    public double calculatePerimeter() {
        if (points.size() < 2) return 0;
        double sum = 0;
        for (int i = 0; i < points.size(); i++) {
            sum += sideLength(i);
        }
        return sum;
    }

    public double getAverageSide() {
        if (points.size() < 2) return 0;
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        if (points.size() < 2) return 0;
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            max = Math.max(max, sideLength(i));
        }
        return max;
    }
}
