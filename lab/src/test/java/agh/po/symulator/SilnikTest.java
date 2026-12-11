package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SilnikTest {

    @Test
    public void testZwiekszObroty() {
        Silnik silnik = new Silnik("Audi", "V8", 8000);
        silnik.uruchom();

        silnik.zwiekszObroty();
        assertEquals(1800, silnik.getObroty());

        for (int i = 0; i < 10; i++) {
            silnik.zwiekszObroty();
        }
        assertEquals(8000, silnik.getObroty());
    }

    @Test
    public void testZmniejszObroty() {
        Silnik silnik = new Silnik("Audi", "V8", 8000);
        silnik.uruchom();

        silnik.zmniejszObroty();
        assertEquals(0, silnik.getObroty());

        silnik.zmniejszObroty();
        assertEquals(0, silnik.getObroty());
    }
}
