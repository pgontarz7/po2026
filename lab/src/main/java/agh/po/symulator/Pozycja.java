package agh.po.symulator;

public class Pozycja {

    double x;
    double y;

    public Pozycja(){
        this.x = 1;
        this.y = 1;
    }

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }


    public void aktualizujPozycje(double deltaX, double deltaY){
        x = x+deltaX;
        y = y+deltaY;
    }

    public double getX(){

        return x;
    }

    public double getY(){

        return y;
    }

    public String getPozycja(){

        String pozycja = "Aktualna pozycja: " + x + " " + y;
        return pozycja;
    }

    public void przemiesc(double dt, double predkosc, Pozycja cel){

        double odleglosc = Math.sqrt(Math.pow(cel.x - x, 2) +
                Math.pow(cel.y - y, 2));

       if (predkosc * dt >= odleglosc) {
           x = cel.x;
           y = cel.y;
           return;
       }

       double dx = predkosc * dt * (cel.x - x) /
                odleglosc;
       double dy = predkosc * dt * (cel.y - y) /
                odleglosc;

       x=x+dx;
       y=y+dy;

    }












}


