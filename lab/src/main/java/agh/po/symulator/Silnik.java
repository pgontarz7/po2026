package agh.po.symulator;

public class Silnik extends Komponent {

    int maxObroty;
    int obroty;

    public Silnik(){
        this.maxObroty = 6000;
    }

    public Silnik(String producent, String model, int maxObroty){
        super(producent, model);
        this.maxObroty = maxObroty;
    }

    public int getMaxObroty(){

        return maxObroty;
    }

    public int getObroty(){

        return obroty;
    }

    public void zwiekszObroty(){
        obroty = obroty + 1000;
        if(obroty > maxObroty){
            obroty = maxObroty;
        }
    }


    public void zmniejszObroty(){
        obroty = obroty - 1000;
        if(obroty < 0){
            obroty = 0;
        }
    }


    public void uruchom(){
        obroty = 800;
        System.out.println("Silnik uruchomiony, obroty: " + obroty);
    }

    public void wylacz(){
        obroty = 0;
        System.out.println("Silnik wylaczony");
    }
}
