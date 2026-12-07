package com.mycompany.sikidomok;

/**
 * A class representing an equilateral triangle, derived from the Sikidom superclass.
 * The triangle is defined by its center point and side length,
 * assuming that one of its sides is parallel to the horizontal axis of the coordinate system,
 * and the other vertices are located above this side.
 */
public class SzabalyosHaromszog extends Sikidom {

    /**
     * Creates a new equilateral triangle with the specified center point and side length.
     *
     * @param kozeppont The Pont object representing the center point (centroid) of the triangle.
     * @param oldal The side length of the triangle (a positive real number).
     */
    public SzabalyosHaromszog(Pont kozeppont, double oldal) {
        super(kozeppont, oldal);
    }

    /**
     * Checks whether the specified point is inside or on the boundary of the equilateral triangle.
     * Based on the geometric position, it calculates the height of the triangle,
     * as well as the Y coordinates of the bottom edge and the vertex relative to the center point,
     * and then checks whether the point lies within the bounding lines.
     *
     * @param p The point to be checked.
     * @return true if the point is inside the triangle or on its boundary, otherwise false.
     */
    @Override
    public boolean tartalmazza(Pont p) {
        double dx = p.getX() - kozeppont.getX();
        double dy = p.getY() - kozeppont.getY();
        
        double magassag = meret * Math.sqrt(3.0) / 2.0;
        
        double alsoY = -magassag / 3.0;
        double felsoY = 2.0 * magassag / 3.0;
        
        if (dy < alsoY) {
            return false;
        }
        
        return dy <= -Math.sqrt(3.0) * Math.abs(dx) + felsoY;
    }
}