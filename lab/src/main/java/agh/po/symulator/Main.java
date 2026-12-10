package agh.po.symulator;

public class Main {
    public static void main(String[] args) {

        Samochod auto = new Samochod();
        auto.wlacz();
        auto.obj_sprzeglo.wcisnij();

        auto.obj_skrzynia.zwiekszBieg();
        auto.obj_pozycja.aktualizuj_pozycje(2, 3);
        System.out.println(auto.obj_pozycja.getPozycja());

        auto.obj_skrzynia.zwiekszBieg();
        auto.obj_pozycja.aktualizuj_pozycje(1.5, -1);
        System.out.println(auto.obj_pozycja.getPozycja());

        auto.obj_skrzynia.zmniejszBieg();
        auto.obj_pozycja.aktualizuj_pozycje(-0.5, 2);
        System.out.println(auto.obj_pozycja.getPozycja());

        auto.aktualny_stan_samochodu();

        Silnik silnik = new Silnik("Audi", "V8", 8000 );
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Bosch", "manual");
        Pozycja pozycja = new Pozycja();
        Sprzeglo sprzeglo = new Sprzeglo("Bosch", "model 1");

        Samochod autoSkladane = new Samochod(silnik, skrzynia, sprzeglo, pozycja);

        autoSkladane.zwiekszPredkosc();
        autoSkladane.aktualny_stan_samochodu();


        autoSkladane.zwiekszPredkosc();
        autoSkladane.aktualny_stan_samochodu();

        autoSkladane.zmniejszPredkosc();
        autoSkladane.aktualny_stan_samochodu();





    }
}
