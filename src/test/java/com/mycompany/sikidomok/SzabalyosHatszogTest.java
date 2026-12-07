package com.mycompany.sikidomok;

import org.junit.Test;
import static org.junit.Assert.*;

public class SzabalyosHatszogTest {

    @Test
    public void testTartalmazza() {
        SzabalyosHatszog hatszog =
                new SzabalyosHatszog(new Pont(0, 0), 4);

        assertTrue(hatszog.tartalmazza(new Pont(0, 0)));
        assertFalse(hatszog.tartalmazza(new Pont(0, 5)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenMeret() {
        new SzabalyosHatszog(new Pont(0, 0), -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenKozeppont() {
        new SzabalyosHatszog(null, 5);
    }
}