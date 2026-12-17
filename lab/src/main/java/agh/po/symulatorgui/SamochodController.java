package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.Group;
import javafx.scene.layout.Pane;


public class SamochodController {
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private Button turnOnButton;
    @FXML private Button turnOffButton;
    @FXML private TextField rpmTextField;
    @FXML private Button throttleUpButton;
    @FXML private Button throttleDownButton;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;
    @FXML private TextField clutchTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;
    @FXML private Pane mapPane;
    @FXML private Group carIcon;

    private Samochod autoSkladane;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;

    public SamochodController() {
        silnik = new Silnik("Audi", "V8", 8000);
        skrzynia = new SkrzyniaBiegow("Bosch", "manual");
        sprzeglo = new Sprzeglo("Bosch", "model 1");
        Pozycja pozycja = new Pozycja();

        autoSkladane = new Samochod(silnik, skrzynia, sprzeglo, pozycja);
    }


    @FXML
    private void onTurnOnButton() {
        System.out.println("klik: wlacz");
        autoSkladane.wlacz();
    }

    @FXML
    private void onTurnOffButton() {
        System.out.println("klik: wylacz");
        autoSkladane.wylacz();
    }


    @FXML
    private void onGearUpButton() {
        System.out.println("klik: bieg w gore");
        try {
            skrzynia.zwiekszBieg();
        } catch (IllegalStateException e) {
            System.out.println("Blad: " + e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        System.out.println("klik: bieg w dol");
        try {
            skrzynia.zmniejszBieg();
        } catch (IllegalStateException e) {
            System.out.println("Blad: " + e.getMessage());
        }
    }

    @FXML
    private void onThrottleUpButton() {
        System.out.println("klik: dodaj gazu");
        silnik.zwiekszObroty();
    }

    @FXML
    private void onThrottleDownButton() {
        System.out.println("klik: ujmij gazu");
        silnik.zmniejszObroty();
    }

    @FXML
    private void onClutchPressButton() {
        System.out.println("klik: wcisnij sprzeglo");
        sprzeglo.wcisnij();
    }

    @FXML
    private void onClutchReleaseButton() {
        System.out.println("klik: zwolnij sprzeglo");
        sprzeglo.zwolnij();
    }
}
