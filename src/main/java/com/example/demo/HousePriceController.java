package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HousePriceController {

    public Button predictButton;
    @FXML
    private TextField areaField;

    @FXML
    private TextField bedroomsField;

    @FXML
    private TextField bathroomsField;

    @FXML
    private TextField storiesField;

    @FXML
    private Label resultLabel;



    HousingModel model = new HousingModel();

    public void initialize() {
        model.trainModel();
    }

    @FXML
    private void predictPrice() {
        double area = Double.parseDouble(areaField.getText());
        double bedrooms = Double.parseDouble(bedroomsField.getText());
        double bathrooms = Double.parseDouble(bathroomsField.getText());
        double stories = Double.parseDouble(storiesField.getText());

        double price = model.predict(area, bedrooms, bathrooms, stories);

        resultLabel.setText("Predicted Price: " + price + " €");
    }}
