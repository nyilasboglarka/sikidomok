package com.mycompany.sikidomok;

import org.junit.Test;
import static org.junit.Assert.*;

public class PontTest {

    @Test
    public void testKoordinatak() {
        Pont pont = new Pont(3.5, -2.5);

        assertEquals(3.5, pont.getX(), 0.0);
        assertEquals(-2.5, pont.getY(), 0.0);
    }

    @Test
    public void testNullaKoordinatak() {
        Pont pont = new Pont(0, 0);

        assertEquals(0.0, pont.getX(), 0.0);
        assertEquals(0.0, pont.getY(), 0.0);
    }
}