package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {

    Sprzeglo sprzeglo2 = new Sprzeglo();

    int aktualnyBieg;
    final int iloscBiegow = 6;

    public SkrzyniaBiegow(){};

    public SkrzyniaBiegow(int aktualnyBieg){
        this.aktualnyBieg = aktualnyBieg;

    }

    public SkrzyniaBiegow(String producent, String model){
        super(producent, model);
    }

    public int getAktualnyBieg() {

        return aktualnyBieg;
    }

    public void zwiekszBieg(){
        if(sprzeglo2.stanSprzęgła==false){
            throw new IllegalStateException("Nie mozna zmienic biegu ");
        }
        if(aktualnyBieg<iloscBiegow){
            aktualnyBieg++;
        }
        System.out.println("Aktualny bieg to:" + aktualnyBieg);
    }

    public void zmniejszBieg(){
        if(!sprzeglo2.stanSprzęgła==false){
            throw new IllegalStateException("Nie mozna zmienic biegu ");
        }
        if(aktualnyBieg!=0){
            aktualnyBieg--;
        }
        System.out.println("Aktualny bieg to:" + aktualnyBieg);
    }



}
