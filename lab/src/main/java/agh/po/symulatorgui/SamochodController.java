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
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;


public class SamochodController {
    public ComboBox carComboBox;
    public TextField modelTextField;
    public TextField registrationTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public Button turnOnButton;
    public Button turnOffButton;
    public TextField rpmTextField;
    public Button throttleUpButton;
    public Button throttleDownButton;
    public TextField gearTextField;
    public Button gearUpButton;
    public Button gearDownButton;
    public TextField clutchTextField;
    public Button clutchPressButton;
    public Button clutchReleaseButton;
    public Pane mapPane;
    public ImageView carImageView;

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
        autoSkladane.wlacz();
    }

    @FXML
    private void onTurnOffButton() {
        autoSkladane.wylacz();
    }


    @FXML
    private void onGearUpButton() {
        skrzynia.zwiekszBieg();
    }

    @FXML
    private void onGearDownButton() {
        skrzynia.zmniejszBieg();
    }

    @FXML
    private void onThrottleUpButton() {
        silnik.zwiekszObroty();
    }

    @FXML
    private void onThrottleDownButton() {
        silnik.zmniejszObroty();
    }

    @FXML
    private void onClutchPressButton() {
        sprzeglo.wcisnij();
    }

    @FXML
    private void onClutchReleaseButton() {
        sprzeglo.zwolnij();
    }
}
