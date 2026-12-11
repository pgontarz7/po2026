package agh.po.symulator;

public class Main {
    public static void main(String[] args) {

        Samochod auto = new Samochod();
        auto.wlacz();
        auto.objSprzeglo.wcisnij();

        auto.objSkrzynia.zwiekszBieg();
        auto.objPozycja.aktualizujPozycje(2, 3);
        System.out.println(auto.objPozycja.getPozycja());

        auto.objSkrzynia.zwiekszBieg();
        auto.objPozycja.aktualizujPozycje(1.5, -1);
        System.out.println(auto.objPozycja.getPozycja());

        auto.objSkrzynia.zmniejszBieg();
        auto.objPozycja.aktualizujPozycje(-0.5, 2);
        System.out.println(auto.objPozycja.getPozycja());

        auto.aktualnyStanSamochodu();

        Silnik silnik = new Silnik("Audi", "V8", 8000 );
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Bosch", "manual");
        Pozycja pozycja = new Pozycja();
        Sprzeglo sprzeglo = new Sprzeglo("Bosch", "model 1");

        Samochod autoSkladane = new Samochod(silnik, skrzynia, sprzeglo, pozycja);

        autoSkladane.zwiekszPredkosc();
        autoSkladane.aktualnyStanSamochodu();


        autoSkladane.zwiekszPredkosc();
        autoSkladane.aktualnyStanSamochodu();

        autoSkladane.zmniejszPredkosc();
        autoSkladane.aktualnyStanSamochodu();

        // petla symulacji ruchu do celu

        Pozycja start = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        double dt = 0.1;
        double v = 10;

        while (start.getX() != cel.getX() || start.getY() != cel.getY()) {
            start.przemiesc(dt, v, cel);
            System.out.printf("(%.2f; %.2f)%n", start.getX(), start.getY());
        }





    }
}
