package agh.po.symulator;

public class Komponent {

    String producent;
    String model;
    double waga;

    public Komponent(){}

    public Komponent(String producent, String model){
        this.producent = producent;
        this.model = model;
    }

    public Komponent(String producent, String model, double waga){
        this.producent = producent;
        this.model = model;
        this.waga = waga;
    }


    public double getWaga(){
        return waga;
    }

    public void setWaga(double waga){
        this.waga = waga;
    }

    public String getProducent(){

        return producent;
    }

    public String getModel(){

        return model;

    }






}
