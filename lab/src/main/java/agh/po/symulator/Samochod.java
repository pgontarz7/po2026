package agh.po.symulator;

public class Samochod {

    Silnik obj_silnik;
    SkrzyniaBiegow obj_skrzynia;
    Sprzeglo obj_sprzeglo;
    Pozycja obj_pozycja;

    public Samochod(){
        obj_silnik = new Silnik();
        obj_skrzynia = new SkrzyniaBiegow();
        obj_sprzeglo = new Sprzeglo();
        obj_pozycja = new Pozycja();
        obj_skrzynia.sprzeglo2 = obj_sprzeglo;
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja){
        this.obj_silnik = silnik;
        this.obj_skrzynia = skrzynia;
        this.obj_sprzeglo = sprzeglo;
        this.obj_pozycja = pozycja;
        this.obj_skrzynia.sprzeglo2 = this.obj_sprzeglo;
    }


    public void aktualny_stan_samochodu(){

        System.out.println("AKTUALNY STAN SAMOCHODU: ");
        System.out.println("aktualne obroty silnika: " + obj_silnik.get_obroty());
        System.out.println("aktualny bieg: " + obj_skrzynia.getAktualnyBieg());
        System.out.println("aktualny stan sprzegla:" + obj_sprzeglo.get_stanSprzęgła());
    }

    public void zwiekszPredkosc(){
        obj_sprzeglo.wcisnij();
        obj_skrzynia.zwiekszBieg();
        obj_sprzeglo.zwolnij();
        obj_silnik.zwiekszObroty();
    }

    public void zmniejszPredkosc(){

        obj_sprzeglo.wcisnij();
        obj_skrzynia.zmniejszBieg();
        obj_sprzeglo.zwolnij();
        obj_silnik.zmniejszObroty();

    }


    public void wlacz(){

        obj_silnik.uruchom();
        obj_skrzynia.aktualnyBieg=0;
    }

    public void wylacz(){

        obj_silnik.wylacz();
    }



    }

