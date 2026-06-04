package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML
    private TextField txt_result;
    private double number1 =0;
    private String operator = "";
    private boolean isStartNumber = true;
    @FXML
    void onCancelClick(ActionEvent event) {
     String currentText = txt_result.getText();
    if (currentText.length() <= 1 || currentText.equals("Алдаа")) {
        txt_result.setText("0");
        isStartNumber = true;
    } else {
        txt_result.setText(currentText.substring(0, currentText.length() - 1));
    }
    }

    @FXML
    void onClearClick(ActionEvent event) {
txt_result.setText("0");
    number1 = 0;
    operator = "";
    isStartNumber = true;
    }

    @FXML
    void onEqualClick(ActionEvent event) {
  String currentText = txt_result.getText();
    if (operator.isEmpty() || currentText.isEmpty() || currentText.equals("Алдаа")) {
        return;
    }

    double number2 = Double.parseDouble(currentText);
    double result = 0;

    switch (operator) {
        case "+":
            result = number1 + number2;
            break;
        case "-":
            result = number1 - number2;
            break;
        case "*":
            result = number1 * number2;
            break;
        case "/":
            if (number2 == 0) {
                txt_result.setText("Алдаа");
                operator = "";
                isStartNumber = true;
                return;
            }
            result = number1 / number2;
            break;
        default:
            return;
    }

    // Бүхэл тоо бол .0 харуулахгүй
    if (result == (long) result) {
        txt_result.setText(String.valueOf((long) result));
    } else {
        txt_result.setText(String.valueOf(result));
    }

    operator = "";
    isStartNumber = true;
    }
    @FXML
    void onNumberClick(ActionEvent event) {
        String number = ((Button) event.getSource()).getText(); 
        if (isStartNumber) {
            txt_result.setText(number);
            isStartNumber = false;
        } else {
            if (number.equals(".") && txt_result.getText().contains(".")) {
                return;
            }
            txt_result.appendText(number);
        }
    }

    @FXML
    void onOperatorClick(ActionEvent event) {
    String currentText = txt_result.getText();
    if(currentText.isEmpty()|| currentText.equals("Алдаа")){
        return;
    }
    number1 = Double.parseDouble(currentText);
    operator= ((Button) event.getSource()).getText(); 
    isStartNumber= true;
    }

    @FXML
    void onPlusMinusClick(ActionEvent event) {
 String currentText = txt_result.getText();
    if (currentText.isEmpty() || currentText.equals("Алдаа")) return;
    
    double value = Double.parseDouble(currentText) * -1;
    
    if (value == (long) value) {
        txt_result.setText(String.valueOf((long) value));
    } else {
        txt_result.setText(String.valueOf(value));
    }
    }
    @FXML
void onSqrClick(ActionEvent event) {
    String currentText = txt_result.getText();
    if (currentText.isEmpty() || currentText.equals("Алдаа")) return;
    
    double value = Double.parseDouble(currentText);
    double result = Math.sqrt(value);
    
    if (value < 0) {
        txt_result.setText("Алдаа");
        return;
    }
    
    if (result == (long) result) {
        txt_result.setText(String.valueOf((long) result));
    } else {
        txt_result.setText(String.valueOf(result));
    }
    isStartNumber = true;
}

@FXML
void onSquaredClick(ActionEvent event) {
    String currentText = txt_result.getText();
    if (currentText.isEmpty() || currentText.equals("Алдаа")) return;
    
    double value = Double.parseDouble(currentText);
    double result = value * value;
    
    if (result == (long) result) {
        txt_result.setText(String.valueOf((long) result));
    } else {
        txt_result.setText(String.valueOf(result));
    }
    isStartNumber = true;
}

}
