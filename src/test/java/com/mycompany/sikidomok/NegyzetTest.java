package com.mycompany.sikidomok;

import org.junit.Test;
import static org.junit.Assert.*;

public class NegyzetTest {

    @Test
    public void testTartalmazza() {
        Negyzet negyzet = new Negyzet(new Pont(0, 0), 4);

        assertTrue(negyzet.tartalmazza(new Pont(0, 0)));
        assertTrue(negyzet.tartalmazza(new Pont(2, 2)));
        assertFalse(negyzet.tartalmazza(new Pont(3, 3)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenMeret() {
        new Negyzet(new Pont(0, 0), -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenKozeppont() {
        new Negyzet(null, 5);
    }
}