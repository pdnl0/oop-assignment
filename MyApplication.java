import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source.txt");

        Scanner sc = new Scanner(file);
        Shape shape = new Shape();

        while (sc.hasNext()) {
            String[] parts = sc.next().split(",");   // e.g. "3,4"
            double x = Double.parseDouble(parts[0]);
            double y = Double.parseDouble(parts[1]);
            shape.addPoint(new Point(x, y));
        }
        sc.close();

        System.out.println("Perimeter:    " + shape.calculatePerimeter());
        System.out.println("Longest side: " + shape.getLongestSide());
        System.out.println("Average side: " + shape.getAverageSide());
    }
}
