package com.mycompany.sikidomok;

import org.junit.Test;
import static org.junit.Assert.*;

public class SzabalyosHaromszogTest {

    @Test
    public void testTartalmazza() {
        SzabalyosHaromszog haromszog =
                new SzabalyosHaromszog(new Pont(0, 0), 4);

        assertTrue(haromszog.tartalmazza(new Pont(0, 0)));
        assertFalse(haromszog.tartalmazza(new Pont(0, -3)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenMeret() {
        new SzabalyosHaromszog(new Pont(0, 0), -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenKozeppont() {
        new SzabalyosHaromszog(null, 5);
    }
}