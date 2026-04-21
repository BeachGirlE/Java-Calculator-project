import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class CalculatorController {
    public CalculatorView myView;
    public CalculatorEngine myEngine;
    public CustomListener calcListener;
    public ConverterListener convertListener;
    //public TipListener tipListener;
    public ConverterDisplay converter;
    public TipCalc tipCalc;
    public JPanel mainPanel;
    public CardLayout cl;

    public CalculatorController() {
        myEngine = new CalculatorEngine();
        myView = new CalculatorView();
        calcListener = new CustomListener();
        convertListener = new ConverterListener();

        myView.setButtonListener(calcListener);
        myView.converter.setButtonListener(convertListener);

    }

    List<String> userInput = new ArrayList<>();
    List<String> digit = new ArrayList<>(Arrays.asList("0", "1", "2", "3", "4", "5", "6", "7", "8", "9"));
    double runningTotal = 0;
    List<String> result = null;
    History newWindow = new History();


    public static boolean checkLastOfList(List<String> userInput) {
        if (userInput == null) {
            return false;
        }
        if (userInput.isEmpty()) {
            userInput.add("0");
            return true;
        }
        String lastString = userInput.getLast();
        char lastChar = lastString.charAt(lastString.length() - 1);
        return (Character.isDigit(lastChar) || lastChar == '.');
    }

    public static List<String> delLastOfList(List<String> userInput) {
        if (userInput == null) {
            return null;
        }
        if (userInput.isEmpty()) {
            System.out.println("Input is empty");

            return userInput;
        }
        String lastString = userInput.getLast();
        System.out.println("lastString 1: " + lastString);
        lastString = lastString.substring(0, lastString.length() - 1);
        //System.out.println("lastString 2: " + lastString);
        userInput.set(userInput.size() - 1, lastString);
        System.out.println("DelLastOfList: " + lastString);
        System.out.println(userInput);
        return userInput;
    }

    public static boolean isLastStringEmpty(List<String> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        String lastString = list.getLast();
        return lastString.isBlank() || lastString.equals("0");
    }

    public static List<String> removeFirst0s(List<String> userInput) {
        if (userInput == null) {
            return null;
        }
        List<String> result = new ArrayList<>(userInput);
        for (int i = 0; i < result.size(); i++) {
            if (result.get(i).charAt(0) == '0') {
                result.set(i, result.get(i).substring(1));
            } else if (result.get(i).charAt(1) == '-') {
                System.out.println(result.get(i));
                if (result.get(i).charAt(2) == '0') {
                    result.set(i, result.get(i).substring(2));
                }
            }
        }
        return result;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        return a / b;
    }

    public double modulus(double a, double b) {
        return a % b;
    }

    public List<String> evaluateExpression(List<String> result) {

        for (int i = 0; i < result.size(); i++) {
            System.out.println(i + ": " + result.get(i));
            String str = result.get(i);
            if (str.charAt(0) == '+') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = add(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for +");
                    return result;
                }
            } else if (str.charAt(0) == '-') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = subtract(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for -");
                    return result;
                }
            } else if (str.charAt(0) == 'x') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = multiply(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for x");
                    return result;
                }
            } else if (str.charAt(0) == '/') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = divide(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for /");
                    return result;
                }
            } else if (str.charAt(0) == '%') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = modulus(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for %");
                    return result;
                }
            } else if (str.charAt(0) == '=') { // Returns runningTotal as a List<String>
                List<String> happy = new ArrayList<>();
                happy.add(Double.toString(runningTotal));
                return happy;
            } else {
                try {
                    runningTotal = Double.parseDouble(str);
                } catch (Exception e) {
                    System.out.println(e + ", (" + str + ")");
                    return result;
                }
            }

        }

        return result;
    }

//    private class TipListener implements ActionListener {
//
//        @Override
//        public void actionPerformed(ActionEvent e) {
//
//            switch (e.getActionCommand()) {
//
//                case "Bill":
//                    mode = TipCalc.InputMode.BILL;
//                    resultArea.setText("Typing: BILL");
//                    return;
//
//                case "Tip":
//                    mode = TipCalc.InputMode.TIP;
//                    resultArea.setText("Typing: TIP %");
//                    return;
//
//                case "DEL":
//                    if (mode == TipCalc.InputMode.BILL) {
//                        String text = billField.getText();
//                        if (text.length() > 0) {
//                            billField.setText(text.substring(0, text.length() - 1));
//                        }
//                    } else {
//                        String text = tipPercentField.getText();
//                        if (text.length() > 0) {
//                            tipPercentField.setText(text.substring(0, text.length() - 1));
//                        }
//                    }
//                    return;
//
//                case "AC":
//                    billField.setText("");
//                    tipPercentField.setText("");
//                    resultArea.setText("Cleared");
//                    return;
//
//                case "=":
//                    calculateTip();
//                    return;
//
//                case "Calculator":
//                    cl = (CardLayout) myView.mainPanel.getLayout();
//                    cl.show(myView.mainPanel, "Calculator");
//                    return;
//                case "History":
//                    newWindow.setVisible(true);
//                    return;
//                case ":)":
//                    int happiness = (int) (Math.random() * 501);
//                    System.out.println(happiness);
//                    billField.setText(String.valueOf(happiness));
//                    return;
//                default:
//                    appendToActiveField(cmd);
//            }
//        }
//    }

    private class ConverterListener implements ActionListener {
        List<String> convertInput = new ArrayList<>();
        @Override
        public void actionPerformed(ActionEvent e){
            switch (e.getActionCommand()){
                case "DEL":
                    if ((e.getActionCommand().equals("DEL")) && !convertInput.isEmpty()) {
                        System.out.println(e.getActionCommand());
                        convertInput = delLastOfList((convertInput));
                        boolean isLastEmpty = isLastStringEmpty(convertInput);
                        if (isLastEmpty || convertInput.getLast().equals("0-")) {
                            convertInput.removeLast();
                        }
                    }
                    break;
                case "AC":
                    convertInput = new ArrayList<>();
                    myView.converter.displayPane.setText("0");
                    break;
                case "History":
                    newWindow.setVisible(true);
                    return;
                case"Simple":
                    cl = (CardLayout) myView.mainPanel.getLayout();
                    cl.show(myView.mainPanel, "Calculator");
                    return;
                case "In -> Ft":
                    double inches = Double.parseDouble(convertInput.getLast());
                    double feet = inches / 12.0;
                    String resultString = (String.format("%.2f", inches) + " in = " + String.format("%.2f", feet) + " ft");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "Ft -> In":
                    feet = Double.parseDouble(convertInput.getLast());
                    inches = feet * 12.0;
                    resultString = (String.format("%.2f", feet) + " ft = " + String.format("%.2f", inches) + " in");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "Ft -> M":
                    feet = Double.parseDouble(convertInput.getLast());
                    double meters = feet * 0.3048;
                    resultString = (String.format("%.2f", feet) + " ft = " + String.format("%.2f", meters) + " m");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "M -> Ft":
                    meters = Double.parseDouble(convertInput.getLast());
                    feet = meters / 0.3048;
                    resultString = (String.format("%.2f", meters) + " m = " + String.format("%.2f", feet) + " ft");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "M -> Mi":
                    meters = Double.parseDouble(convertInput.getLast());
                    double miles = meters / 1609.344;
                    resultString = (String.format("%.2f", meters) + " m = " + String.format("%.2f", miles) + " mi");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "Mi -> M":
                    miles = Double.parseDouble(convertInput.getLast());
                    meters = miles * 1609.344;
                    resultString = (String.format("%.2f", miles) + " mi = " + String.format("%.2f", meters) + " m");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "Mi -> Ft":
                    miles = Double.parseDouble(convertInput.getLast());
                    feet = miles * 5280;
                    resultString = (String.format("%.2f", miles) + " mi = " + String.format("%.2f", feet) + " ft");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "Ft -> Mi":
                    feet = Double.parseDouble(convertInput.getLast());
                    miles = feet / 5280;
                    resultString = (String.format("%.2f", feet) + " ft = " + String.format("%.2f", miles) + " mi");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "°F -> °C":
                    double fahs = Double.parseDouble(convertInput.getLast());
                    double cels = (fahs - 32) / 1.8;
                    resultString = (String.format("%.2f", fahs) + " °F = " + String.format("%.2f", cels) + " °C");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                case "°C -> °F":
                    cels = Double.parseDouble(convertInput.getLast());
                    fahs = (cels * 1.8) + 32;
                    resultString = (String.format("%.2f", cels) + " °C = " + String.format("%.2f", fahs) + " °F");
                    myView.converter.displayPane.setText(resultString);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);
                    return;
                default:
                    if (digit.contains(e.getActionCommand()) || e.getActionCommand().equals(".")) {
                        if (checkLastOfList(convertInput)) {
                            String last = convertInput.getLast();
                            convertInput.removeLast();
                            convertInput.add(last + e.getActionCommand());
                        }
                    }

            }
            System.out.println("Input0: " + convertInput);
            result = removeFirst0s(convertInput); //remove the temp 0s
            System.out.println("result: " + result); //log result
            String textResult = String.join(",", result); //make the list into a string
            textResult = textResult.replace(",", " "); //make the "," into " " for looks
            if (textResult.isEmpty()) {
                myView.converter.displayPane.setText("0"); //update to temp 0
            } else {
                myView.converter.displayPane.setText(textResult); //update display
            }
        }
    }
    private class CustomListener implements ActionListener {
        /**
         * Invoked when an action occurs.
         *
         * @param e the event to be processed
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("action: " + userInput);
            System.out.println(e.getActionCommand());
            switch (e.getActionCommand()) {
                case "DEL":
                    System.out.println(e.getActionCommand());
                    userInput = delLastOfList((userInput));
                    boolean isLastEmpty = isLastStringEmpty(userInput);
                    if (isLastEmpty || userInput.getLast().equals("0-")) {
                        userInput.removeLast();
                    }
                    break;
                case "AC":
                    userInput = new ArrayList<>();
                    myView.displayPane.setText("0");
                    break;
                case "±":
                    String lastString = userInput.getLast();
                    System.out.println("last: " + lastString);
                    if (!removeFirst0s(userInput).getLast().isEmpty()) {
                        boolean isNegative = false;
                        if (!lastString.equals("0")) {
                            isNegative = removeFirst0s(userInput).getLast().substring(0, 1).equals("-");
                        }
                        if (isNegative) {
                            lastString = "0" + lastString.substring(2, lastString.length());
                        } else {
                            lastString = "0-" + lastString.substring(1, lastString.length());
                        }
                        userInput.set(userInput.size() - 1, lastString);
                    }
                    break;
                case "History":
                    newWindow.setVisible(true);
                    return;
                case "Tip":
                    cl = (CardLayout) myView.mainPanel.getLayout();
                    cl.show(myView.mainPanel, "Tip");
                    return;
                case "Converter":
                    cl = (CardLayout) myView.mainPanel.getLayout();
                    cl.show(myView.mainPanel, "Converter");
                    return;

                case ":)":
                    int happiness = (int) (Math.random() * 501);
                    System.out.println(happiness);
                    return;
                default:
                    if (digit.contains(e.getActionCommand()) || e.getActionCommand().equals(".")) {
                        if (checkLastOfList(userInput)) {
                            String last = userInput.getLast();
                            userInput.removeLast();
                            userInput.add(last + e.getActionCommand());
                        }
                    } else if (!userInput.isEmpty() && !e.getActionCommand().equals("±")) {
                        userInput.add("0" + e.getActionCommand());
                        userInput.add("0");
                    } else if (userInput.isEmpty() && !e.getActionCommand().equals("±")) {
                        userInput.add("00");
                        userInput.add("0" + e.getActionCommand());
                        userInput.add("0");
                    }
            }
            System.out.println("Input0: " + userInput);
            result = removeFirst0s(userInput); //remove the temp 0s
            System.out.println("result: " + result); //log result
            String textResult = String.join(",", result); //make the list into a string
            textResult = textResult.replace(",", " "); //make the "," into " " for looks
            if (textResult.isEmpty()) {
                myView.displayPane.setText("0"); //update to temp 0
            } else {
                myView.displayPane.setText(textResult); //update display
            }

//            if (e.getActionCommand().equals("AC")) {
//                userInput = new ArrayList<>();
//                myView.displayPane.setText("0");
//            } else { // Function to take are of other buttons clicked.
//                // move to default of switch case
//                if (digit.contains(e.getActionCommand()) || e.getActionCommand().equals(".")) {
//                    if (checkLastOfList(userInput)) {
//                        String last = userInput.getLast();
//                        userInput.removeLast();
//                        userInput.add(last + e.getActionCommand());
//                    }
//                } // skip down to... you'll find it ;)
//                else if ((e.getActionCommand().equals("DEL")) && !userInput.isEmpty()) {
//                    System.out.println(e.getActionCommand());
//                    userInput = delLastOfList((userInput));
//                    boolean isLastEmpty = isLastStringEmpty(userInput);
//                    if (isLastEmpty || userInput.getLast().equals("0-")) {
//                        userInput.removeLast();
//                    }
//                } else {
//                    if (!userInput.isEmpty() && !e.getActionCommand().equals("±")) {
//                        userInput.add("0" + e.getActionCommand());
//                        userInput.add("0");
//                    } else if (userInput.isEmpty() && !e.getActionCommand().equals("±")) {
//                        userInput.add("00");
//                        userInput.add("0" + e.getActionCommand());
//                        userInput.add("0");
//                    }
//                }
//                if (e.getActionCommand().equals("±")) {
//
//                    String lastString = userInput.getLast();
//                    System.out.println("last: " + lastString);
//                    if (!removeFirst0s(userInput).getLast().isEmpty()) {
//                        boolean isNegative = false;
//                        if (!lastString.equals("0")) {
//                            isNegative = removeFirst0s(userInput).getLast().substring(0, 1).equals("-");
//                        }
//                        if (isNegative) {
//                            lastString = "0" + lastString.substring(2, lastString.length());
//                        } else {
//                            lastString = "0-" + lastString.substring(1, lastString.length());
//                        }
//                        userInput.set(userInput.size() - 1, lastString);
//                    }
//                }
//                // ...HERE!
//                System.out.println("Input0: " + userInput);
//                result = removeFirst0s(userInput); //remove the temp 0s
//                System.out.println("result: " + result); //log result
//                String textResult = String.join(",", result); //make the list into a string
//                textResult = textResult.replace(",", " "); //make the "," into " " for looks
//                if (textResult.isEmpty()) {
//                    myView.displayPane.setText("0"); //update to temp 0
//                } else {
//                    myView.displayPane.setText(textResult); //update display
//                } // now stop
//
//            }
                switch (e.getActionCommand()) {
                    case "=":
                        List<String> happy = evaluateExpression(result);
                if (happy.size() == 1) {
                    // It is possible to continue mathing after equal sign is pressed
                    userInput = new ArrayList<>();
                    userInput.add("0" + happy.get(0));
                    myView.displayPane.setText(happy.get(0));
                    String resultString = result.toString();
                    resultString = resultString.replaceAll("[\\[\\]\\,]", "");
                    System.out.println("User Input String: " + resultString + runningTotal);
                    newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString + runningTotal);
                }
                        break;

                }
        }

    }
}

