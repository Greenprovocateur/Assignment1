package models;

import java.util.ArrayList;

public class Shape {
    private final ArrayList<Point> points = new ArrayList<>();

    // container of Points (e.g. ArrayList<Point>)

    public void addPoint(Point point){
        points.add(point);
    }
    // addPoint(Point) - adds to the container

    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0;
             i < points.toArray().length - 1; i++) {
            Point current = points.get(i);
            Point next = points.get(i + 1);
            perimeter += current.distance(next);

        }

        return perimeter;
    }// calculatePerimeter()

    public double getAverageSide() {
        double perimeter = calculatePerimeter();
        return perimeter / points.size();
    } // getAverageSide()

    public double getLongestSide() {
        double longest = 0;

        for (int i = 0; i < points.size() - 1; i++) {
            Point current = points.get(i);
            Point next = points.get(i + 1);
            double side = current.distance(next);
            if (side > longest) {
                longest = side;
            }
        }

        return longest;
    } // getLongestSide()



}
