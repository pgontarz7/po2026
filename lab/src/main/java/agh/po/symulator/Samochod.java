package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod {

    Silnik objSilnik;
    SkrzyniaBiegow objSkrzynia;
    Sprzeglo objSprzeglo;
    Pozycja objPozycja;
    String model;
    String nrRejestracyjny;
    double wagaNadwozia;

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

    public Samochod(String model, String nrRejestracyjny, double wagaNadwozia, Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo, Pozycja pozycja){
        this(silnik, skrzynia, sprzeglo, pozycja);
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.wagaNadwozia = wagaNadwozia;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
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

    public double getPredkosc() {
        int bieg = objSkrzynia.getAktualnyBieg();
        if (bieg == 0) {
            return 0;
        }
        return objSilnik.getObroty() * bieg / 100.0;
    }

    public double getWagaNadwozia() {
        return wagaNadwozia;
    }

    public double getWaga() {
        return wagaNadwozia + objSilnik.getWaga() + objSkrzynia.getWaga() + objSprzeglo.getWaga();
    }


    public void aktualnyStanSamochodu(){

        System.out.println("AKTUALNY STAN SAMOCHODU: ");
        System.out.println("aktualne obroty silnika: " + objSilnik.getObroty());
        System.out.println("aktualny bieg: " + objSkrzynia.getAktualnyBieg());
        System.out.println("aktualny stan sprzegla:" + objSprzeglo.getStanSprzegla());
    }

    public void zwiekszBieg(){
        objSkrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg(){
        objSkrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void wcisnijSprzeglo(){
        objSprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo(){
        objSprzeglo.zwolnij();
        notifyListeners();
    }


    public void zwiekszObroty(){
        objSilnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty(){
        objSilnik.zmniejszObroty();
        notifyListeners();
    }



    public void zwiekszPredkosc(){
        objSprzeglo.wcisnij();
        objSkrzynia.zwiekszBieg();
        objSprzeglo.zwolnij();
        objSilnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszPredkosc(){

        objSprzeglo.wcisnij();
        objSkrzynia.zmniejszBieg();
        objSprzeglo.zwolnij();
        objSilnik.zmniejszObroty();
        notifyListeners();
    }


    public void wlacz(){

        objSilnik.uruchom();
        objSkrzynia.aktualnyBieg=0;
        notifyListeners();
    }

    public void wylacz(){

        objSilnik.wylacz();
        objSkrzynia.aktualnyBieg=0;
        notifyListeners();
    }


    private final List<SamochodListener> listeners = new
            ArrayList<>();
    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l)
    { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }








}

