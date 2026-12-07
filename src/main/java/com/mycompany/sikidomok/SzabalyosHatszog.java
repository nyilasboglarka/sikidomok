package com.mycompany.sikidomok;

/**
 * A class representing a regular hexagon, derived from the Sikidom superclass.
 * The hexagon is defined by its center point and side length, assuming
 * that one of its sides is parallel to the horizontal axis of the coordinate system.
 */
public class SzabalyosHatszog extends Sikidom {

    /**
     * Creates a new regular hexagon with the specified center point and side length.
     *
     * @param kozeppont The Pont object representing the center of the hexagon.
     * @param oldal The side length of the hexagon
     */
    public SzabalyosHatszog(Pont kozeppont, double oldal) {
        super(kozeppont, oldal);
    }

    /**
     * Checks whether the specified point is inside or on the boundary of the regular hexagon.
     * It checks whether the point lies within the height of the hexagon in the Y direction,
     * and then excludes points outside the hexagon based on the equations of the slanted edges.
     *
     * @param p The point to be checked.
     * @return true if the point is inside the hexagon or on its boundary, otherwise false.
     */
    @Override
    public boolean tartalmazza(Pont p) {
        double dx = Math.abs(p.getX() - kozeppont.getX());
        double dy = Math.abs(p.getY() - kozeppont.getY());
        
        double magassagFele = meret * Math.sqrt(3.0) / 2.0;
        
        if (dy > magassagFele) {
            return false;
        }
        
        return dx + dy / Math.sqrt(3.0) <= meret;
    }
}