package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.control.Alert;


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

    @FXML
    public void initialize() {
        Silnik silnikFiat = new Silnik("Audi", "V8", 8000);
        SkrzyniaBiegow skrzyniaFiat = new SkrzyniaBiegow("Bosch", "manual");
        Sprzeglo sprzegloFiat = new Sprzeglo("Bosch", "model 1");
        silnikFiat.setWaga(180);
        skrzyniaFiat.setWaga(60);
        sprzegloFiat.setWaga(10);
        samochody.add(new Samochod("Fiat", "KR 12345", 900, silnikFiat, skrzyniaFiat, sprzegloFiat, new Pozycja()));

        Silnik silnikAudi = new Silnik("Audi", "V6", 7000);
        SkrzyniaBiegow skrzyniaAudi = new SkrzyniaBiegow("ZF", "manual");
        Sprzeglo sprzegloAudi = new Sprzeglo("Sachs", "model 2");
        silnikAudi.setWaga(200);
        skrzyniaAudi.setWaga(70);
        sprzegloAudi.setWaga(12);
        samochody.add(new Samochod("Audi", "KR 67890", 1300, silnikAudi, skrzyniaAudi, sprzegloAudi, new Pozycja()));

        Silnik silnikToyota = new Silnik("Toyota", "R4", 6500);
        SkrzyniaBiegow skrzyniaToyota = new SkrzyniaBiegow("Aisin", "manual");
        Sprzeglo sprzegloToyota = new Sprzeglo("Exedy", "model 3");
        silnikToyota.setWaga(150);
        skrzyniaToyota.setWaga(55);
        sprzegloToyota.setWaga(9);
        samochody.add(new Samochod("Toyota", "KR 24680", 1050, silnikToyota, skrzyniaToyota, sprzegloToyota, new Pozycja()));

        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        autoSkladane = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            autoSkladane = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }


    @FXML
    private void onTurnOnButton() {
        System.out.println("klik: wlacz");
        autoSkladane.wlacz();
        refresh();
    }

    @FXML
    private void onTurnOffButton() {
        System.out.println("klik: wylacz");
        autoSkladane.wylacz();
        refresh();
    }


    @FXML
    private void onGearUpButton() {
        System.out.println("klik: bieg w gore");
        try {
            autoSkladane.getSkrzynia().zwiekszBieg();
        } catch (IllegalStateException e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        System.out.println("klik: bieg w dol");
        try {
            autoSkladane.getSkrzynia().zmniejszBieg();
        } catch (IllegalStateException e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onThrottleUpButton() {
        System.out.println("klik: dodaj gazu");
        autoSkladane.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onThrottleDownButton() {
        System.out.println("klik: ujmij gazu");
        autoSkladane.getSilnik().zmniejszObroty();
        refresh();
    }

    @FXML
    private void onClutchPressButton() {
        System.out.println("klik: wcisnij sprzeglo");
        autoSkladane.getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onClutchReleaseButton() {
        System.out.println("klik: zwolnij sprzeglo");
        autoSkladane.getSprzeglo().zwolnij();
        refresh();
    }

    private void refresh() {
        modelTextField.setText(autoSkladane.getModel());
        registrationTextField.setText(autoSkladane.getNrRejestracyjny());
        speedTextField.setText(String.valueOf(autoSkladane.getPredkosc()));
        weightTextField.setText(String.format("%.0f", autoSkladane.getWaga()));
        rpmTextField.setText(String.valueOf(autoSkladane.getSilnik().getObroty()));
        gearTextField.setText(String.valueOf(autoSkladane.getSkrzynia().getAktualnyBieg()));
        clutchTextField.setText(autoSkladane.getSprzeglo().getStanSprzegla() ? "wciśnięte" : "zwolnione");

        carIcon.setTranslateX(autoSkladane.getPozycja().getX());
        carIcon.setTranslateY(autoSkladane.getPozycja().getY());
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }


    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();






}
