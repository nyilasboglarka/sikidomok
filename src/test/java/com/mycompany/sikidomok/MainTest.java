package com.mycompany.sikidomok;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.Test;
import static org.junit.Assert.*;

public class MainTest {

    private String futtat(String pont, String fajlNev) throws Exception {
        ByteArrayOutputStream kimenet = new ByteArrayOutputStream();
        Main.run(new ByteArrayInputStream((pont + " " + fajlNev).getBytes("UTF-8")),
                new PrintStream(kimenet, true, "UTF-8"));
        return kimenet.toString("UTF-8");
    }

    @Test
    public void testVegyesTalalat() throws Exception {
        String ki = futtat("0 0", "input3.txt");
        assertTrue(ki.contains("Osszesen 1 db sikidom tartalmazza a pontot"));
    }

    @Test
    public void testMindenTipus() throws Exception {
        String ki = futtat("0 0", "input.txt");
        assertTrue(ki.contains("Osszesen 3 db sikidom tartalmazza a pontot"));
    }

    @Test
    public void testNemLetezoFajl() throws Exception {
        String ki = futtat("0 0", "nemletezik.txt");
        assertTrue(ki.contains("A megadott fajl nem talalhato"));
    }

    @Test
    public void testHibasFajlTartalom() throws Exception {
        String ki = futtat("0 0", "hibas.txt");
        assertTrue(ki.contains("A fajl tartalma hibas"));
    }
}