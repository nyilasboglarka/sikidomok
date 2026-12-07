package com.mycompany.sikidomok;
/**
 * A class representing a square, derived from the Sikidom superclass.
 * The square is defined by its center point and side length, which is stored
 * in the meret field of the superclass, assuming that its sides are parallel
 * to the coordinate axes.
 */
public class Negyzet extends Sikidom {
/**
     * Creates a new square with the specified center point and side length.
     *
     * @param kozeppont The Pont object representing the center of the square.
     * @param oldal The side length of the square
     */
    public Negyzet(Pont kozeppont, double oldal) {
        super(kozeppont, oldal);
    }
    /**
     * Checks whether the specified point is inside or on the boundary of the square.
     * For a square parallel to the coordinate axes, the point is inside if its distance
     * from the center in both the X and Y directions is at most half of the side length.
     *
     * @param p The point to be checked.
     * @return true if the point is inside the square or on its boundary, otherwise false.
     */

    @Override
    public boolean tartalmazza(Pont p) {
        double dx = Math.abs(p.getX() - kozeppont.getX());
        double dy = Math.abs(p.getY() - kozeppont.getY());
        double felOldal = meret / 2.0;
        
        return (dx <= felOldal) && (dy <= felOldal);
    }
}