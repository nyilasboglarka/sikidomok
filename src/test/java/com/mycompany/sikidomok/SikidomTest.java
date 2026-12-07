package com.mycompany.sikidomok;

import org.junit.Test;
import static org.junit.Assert.*;

public class SikidomTest {

    @Test
    public void testErvenyesSikidom() {
        Sikidom sikidom = new Sikidom(new Pont(0, 0), 5) {
            @Override
            public boolean tartalmazza(Pont p) {
                return true;
            }
        };

        assertNotNull(sikidom);
    }

    @Test
    public void testErvenytelenMeret() {
        try {
            new Sikidom(new Pont(0, 0), -5) {
                @Override
                public boolean tartalmazza(Pont p) {
                    return true;
                }
            };
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
        }
    }

    @Test
    public void testZeroMeret() {
        try {
            new Sikidom(new Pont(0, 0), 0) {
                @Override
                public boolean tartalmazza(Pont p) {
                    return true;
                }
            };
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
        }
    }

    @Test
    public void testErvenytelenKozeppont() {
        try {
            new Sikidom(null, 5) {
                @Override
                public boolean tartalmazza(Pont p) {
                    return true;
                }
            };
            fail("IllegalArgumentException expected");
        } catch (IllegalArgumentException e) {
        }
    }
}