package com.mycompany.sikidomok;

import org.junit.Test;
import static org.junit.Assert.*;

public class KorTest {

    @Test
    public void testTartalmazza() {
        Kor kor = new Kor(new Pont(0, 0), 5);

        assertTrue(kor.tartalmazza(new Pont(0, 0)));
        assertTrue(kor.tartalmazza(new Pont(5, 0)));
        assertFalse(kor.tartalmazza(new Pont(6, 0)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenMeret() {
        new Kor(new Pont(0, 0), -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testErvenytelenKozeppont() {
        new Kor(null, 5);
    }
}