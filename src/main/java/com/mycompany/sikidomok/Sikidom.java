package com.mycompany.sikidomok;

/**
 * An abstract superclass representing geometric shapes.
 * This class contains common properties: the center point and size,
 * which are inherited by the concrete shapes derived from it (Circle, Square, stb.).
 */
public abstract class Sikidom {
    /** The center point of the geometric shape in the coordinate system. */
    protected Pont kozeppont;
    /** The characteristic size of the geometric shape (the radius for a circle and the side length for others). */
    protected double meret; 

    /**
     * Creates a new geometric shape with the specified center point and size.
     * @param kozeppont The Pont object representing the center of the geometric shape.
     * @param meret The size of the geometric shape (radius or side length, depending on the shape).
     * @throws IllegalArgumentException if the size is not positive or the center point is null.
     */
    public Sikidom(Pont kozeppont, double meret) {
        if (kozeppont == null) {
            throw new IllegalArgumentException("A kozeppont nem lehet null!");
        }
        if (meret <= 0) {
            throw new IllegalArgumentException("A meret > 0 kell legyen");
        }
        this.kozeppont = kozeppont;
        this.meret = meret;
    }

    /**
     * Determines whether the specified point is located inside the geometric shape.
     * Because each geometric shape has different mathematical properties, this method
     * must be implemented by the derived classes.
     *
     * @param p The point to be checked in the coordinate system.
     * @return true if the point is inside the geometric shape or on its boundary, otherwise false.
     */
    public abstract boolean tartalmazza(Pont p);
}