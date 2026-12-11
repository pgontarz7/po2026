package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void testJedenKrok() {
        Pozycja start = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);

        start.przemiesc(0.1, 10, cel);

        assertEquals(0.6, start.getX(), 0.0001);
        assertEquals(0.8, start.getY(), 0.0001);
    }

    @Test
    public void testDojazdDoCelu() {
        Pozycja start = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);

        for (int i = 0; i < 5; i++) {
            start.przemiesc(0.1, 10, cel);
        }

        assertEquals(3, start.getX(), 0.0001);
        assertEquals(4, start.getY(), 0.0001);
    }
}
