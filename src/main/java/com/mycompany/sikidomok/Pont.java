package com.mycompany.sikidomok;

/**
 * A class representing a point in a two-dimensional coordinate system.
 */
public class Pont {
    private final double x;
    private final double y;

    /**
     * Creates a new point with the specified X and Y coordinates.
     *
     * @param x The horizontal X coordinate of the point.
     * @param y The vertical Y coordinate of the point.
     */
    public Pont(double x, double y) {
        this.x = x;
        this.y = y;
    }
    /**
     * Returns the X coordinate of the point.
     *
     * @return The value of the X coordinate.
     */
    public double getX() {
        return x;
    }
    /**
     * Returns the Y coordinate of the point.
     *
     * @return The value of the Y coordinate.
     */
    public double getY() {
        return y;
    }
}