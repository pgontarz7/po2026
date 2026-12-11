package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void testZwiekszBieg() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow();
        skrzynia.sprzeglo.wcisnij();

        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        for (int i = 0; i < 10; i++) {
            skrzynia.zwiekszBieg();
        }
        assertEquals(6, skrzynia.getAktualnyBieg());
    }

    @Test
    public void testZmniejszBieg() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow();
        skrzynia.sprzeglo.wcisnij();

        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());
    }

    @Test
    public void testZmianaBieguBezSprzegla() {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow();

        assertThrows(IllegalStateException.class, () -> skrzynia.zwiekszBieg());
    }
}
