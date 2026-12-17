package agh.po.symulator;

public class Samochod {

    Silnik objSilnik;
    SkrzyniaBiegow objSkrzynia;
    Sprzeglo objSprzeglo;
    Pozycja objPozycja;

    public Samochod(){
        objSilnik = new Silnik();
        objSkrzynia = new SkrzyniaBiegow();
        objSprzeglo = new Sprzeglo();
        objPozycja = new Pozycja();
        objSkrzynia.sprzeglo = objSprzeglo;
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja){
        this.objSilnik = silnik;
        this.objSkrzynia = skrzynia;
        this.objSprzeglo = sprzeglo;
        this.objPozycja = pozycja;
        this.objSkrzynia.sprzeglo = this.objSprzeglo;
    }


    public Silnik getSilnik() {
        return objSilnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return objSkrzynia;
    }

    public Sprzeglo getSprzeglo() {
        return objSprzeglo;
    }

    public Pozycja getPozycja() {
        return objPozycja;
    }

    // predkosc liczona z obrotow i biegu (przelicznik umowny)
    public double getPredkosc() {
        int bieg = objSkrzynia.getAktualnyBieg();
        if (bieg == 0) {
            return 0;
        }
        return objSilnik.getObroty() * bieg / 100.0;
    }

    // waga samochodu = suma wag komponentow
    public double getWaga() {
        return objSilnik.getWaga() + objSkrzynia.getWaga() + objSprzeglo.getWaga();
    }


    public void aktualnyStanSamochodu(){

        System.out.println("AKTUALNY STAN SAMOCHODU: ");
        System.out.println("aktualne obroty silnika: " + objSilnik.getObroty());
        System.out.println("aktualny bieg: " + objSkrzynia.getAktualnyBieg());
        System.out.println("aktualny stan sprzegla:" + objSprzeglo.getStanSprzegla());
    }

    public void zwiekszPredkosc(){
        objSprzeglo.wcisnij();
        objSkrzynia.zwiekszBieg();
        objSprzeglo.zwolnij();
        objSilnik.zwiekszObroty();
    }

    public void zmniejszPredkosc(){

        objSprzeglo.wcisnij();
        objSkrzynia.zmniejszBieg();
        objSprzeglo.zwolnij();
        objSilnik.zmniejszObroty();

    }


    public void wlacz(){

        objSilnik.uruchom();
        objSkrzynia.aktualnyBieg=0;
    }

    public void wylacz(){

        objSilnik.wylacz();
        objSkrzynia.aktualnyBieg=0;
    }



    }

