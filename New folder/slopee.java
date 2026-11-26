/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package analyzer;

/**
 *
 * @author QUINONES_CPE113
 */
public class slopee {
// private attributes

    private double x;
    private double y;

    //constructor
    public slopee(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // getters
    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    // calculate Euclidean distance to another EngineeringPoint
    public double calculateDistance(slopee point) {
        double deltaX = point.getX() - this.x;
        double deltaY = point.getY() - this.y;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }

    // calculate slope to another EngineeringPoint
    public double calculateSlope(slopee point) {
        double deltaX = point.getX() - this.x;

        // prevent division by zero when points share the same X-coordinate
        if (deltaX == 0) {
            throw new ArithmeticException("Undefined (vertical line)");
        }

        double deltaY = point.getY() - this.y;
        return deltaY / deltaX;
    }
}
