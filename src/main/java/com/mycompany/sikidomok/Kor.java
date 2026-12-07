package com.mycompany.sikidomok;
/**
 * A class representing a circle, derived from the Sikidom superclass.
 * The circle is defined by its center point and radius, which is stored
 * in the meret field of the superclass.
 */
public class Kor extends Sikidom {
    /**
     * Creates a new circle with the specified center point and radius.
     *
     * @param kozeppont The Pont object representing the center of the circle.
     * @param sugar The radius of the circle
     */
    public Kor(Pont kozeppont, double sugar) {
        super(kozeppont, sugar);
    }
    /**
     * Checks whether the specified point is inside or on the boundary of the circle.
     * The calculation is based on the Pythagorean theorem (the square of the distance
     * between the point and the center must not be greater than the square of the radius).
     *
     * @param p The point to be checked.
     * @return true if the point is inside the circle or on its boundary, otherwise false.
     */
    @Override
    public boolean tartalmazza(Pont p) {
        double dx = p.getX() - kozeppont.getX();
        double dy = p.getY() - kozeppont.getY();
        return (dx * dx + dy * dy) <= (meret * meret);
    }
}