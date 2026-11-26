/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package analyzer;

/**
 *
 * @author QUINONES_CPE113
 */
public class Analyzer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
// create at least three EngineeringPoint objects
        slopee pointA = new slopee(3, 4);
        slopee pointB = new slopee(9, 12);
        slopee pointC = new slopee(9, 20); // shares X with Point B

        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====\n");

        // standard diagonal line (Point A to Point B)
        analyzeSegment("Point A", pointA, "Point B", pointB);

        // vertical line with undefined slope (Point B to Point C)
        analyzeSegment("Point B", pointB, "Point C", pointC);

        // updating coordinates via setters and re-evaluating (Point A to Point C)
        pointC.setX(15);
        pointC.setY(4);
        analyzeSegment("Point A", pointA, "Point C (Updated)", pointC);
    }

    private static void analyzeSegment(String label1, slopee p1, String label2, slopee p2) {
        System.out.println(label1 + ": " + p1);
        System.out.println(label2 + ": " + p2);
        System.out.println();

        double distance = p1.calculateDistance(p2);
        System.out.printf("Distance: %.2f units%n", distance);

        try {
            double slope = p1.calculateSlope(p2);
            System.out.printf("Slope: %.2f%n", slope);
        } catch (ArithmeticException e) {
            System.out.println("Slope: " + e.getMessage());
        }

    }
}
