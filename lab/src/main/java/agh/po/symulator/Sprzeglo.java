package agh.po.symulator;

public class Sprzeglo extends Komponent {

    boolean stanSprzęgła;

    public Sprzeglo(){}

    public Sprzeglo(String producent, String model){
        super(producent, model);
    }

    public void wcisnij(){
        stanSprzęgła = true;
    }

    public void zwolnij(){
        stanSprzęgła = false;
    }

    public boolean get_stanSprzęgła(){
        return stanSprzęgła;
    }




}
