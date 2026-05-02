package com.multicodedev.buttoncalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CalculatorController {
    @FXML
    TextArea textArea;
    StringBuilder stringBuilder = new StringBuilder();

    public void addDigit(ActionEvent event) {
        stringBuilder.append(((Button) event.getSource()).getText());
        printStringBuilder();
    }

    public void addNegativeSign() {
        stringBuilder.append("-");
        printStringBuilder();
    }

    public void addSymbol(ActionEvent event) {
        stringBuilder.append(" ").append(((Button) event.getSource()).getText()).append(" ");
        printStringBuilder();
    }

    public void deleteLastSymbol(ActionEvent event) {
        int lastIndex = stringBuilder.length() - 1;
        int length = stringBuilder.length();
        if(length > 0)
            if(Character.isDigit(stringBuilder.charAt(lastIndex)) ||
                    stringBuilder.charAt(lastIndex) == '.' ||
                    stringBuilder.charAt(lastIndex) == '-')
                stringBuilder.delete(length-1, length);
            else
                stringBuilder.delete(length-3, length);
        printStringBuilder();
    }

    public void calculateEquation(ActionEvent event) {
        List<String> parsedResult = Arrays.stream(stringBuilder.toString().split(" ")).toList();
        AtomicInteger operationCount = new AtomicInteger();
        AtomicInteger numberCount = new AtomicInteger();
        List<String> operationsToUse = new ArrayList<>();
        List<Double> numbersToUse = new ArrayList<>();
        List<Integer> operationOrder = new ArrayList<>();

        parsedResult.forEach( (string) -> {
            try {
                numbersToUse.add(Double.parseDouble(string));
                numberCount.getAndIncrement();
            } catch (NumberFormatException e) {
                operationCount.getAndIncrement();
                operationsToUse.add(string);
                if (string.equals("*") || string.equals("/")) {
                    operationOrder.add(operationCount.get() - 1);
                }
            }
        });


        for(int i = 0; i < operationsToUse.size(); i++) {
            if(!operationOrder.contains(i)) {
                operationOrder.add(i);
            }
        }

        if(numberCount.get() - 1 != operationCount.get()) {
            stringBuilder = new StringBuilder("Error, Invalid Input!");
            printStringBuilder();
            stringBuilder = new StringBuilder();
            return;
        }

        while(numbersToUse.size() != 1) {
            int index = operationOrder.remove(0);
            for(int i = 0; i < operationOrder.size(); i++) {
                if(operationOrder.get(i) != 0) // shift down index to match numbers to use
                    operationOrder.set(i, operationOrder.get(i) - 1);
            }

            double num1 = numbersToUse.remove(index);
            double num2 = numbersToUse.remove(index);
            numbersToUse.add(index, getSingleCalculation(operationsToUse.remove(index), num1, num2));
        }

        stringBuilder.append(" = ").append(String.format("%,.4f", numbersToUse.get(0)));
        printStringBuilder();
        stringBuilder = new StringBuilder();
    }

    private double getSingleCalculation(String operation, double num1, double num2) {
        return switch (operation) {
            case "+" -> (num1 + num2);
            case "-" -> (num1 - num2);
            case "*" -> (num1 * num2);
            case "/" -> (num1 / num2);
            default -> 0.0;
        };
    }

    private void printStringBuilder() {
        textArea.setText(stringBuilder.toString());
    }

    public void clearStringBuilder() {
        stringBuilder = new StringBuilder();
        printStringBuilder();
    }
}
