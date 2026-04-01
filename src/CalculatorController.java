import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class CalculatorController {
    public CalculatorView myView;
    public CalculatorEngine myEngine;
    public CustomListener myListener;

    public CalculatorController() {
        myEngine = new CalculatorEngine();
        myView = new CalculatorView();
        myListener = new CustomListener();

        myView.setButtonListener(myListener);

    }
    List<String> userInput = new ArrayList<>();
    List<String> digit = new ArrayList<>(Arrays.asList("0", "1", "2", "3", "4", "5", "6", "7", "8", "9"));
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
        //System.out.println("lastString 1: " + lastString);
        lastString = lastString.substring(0, lastString.length() - 1);
        //System.out.println("lastString 2: " + lastString);
        userInput.set(userInput.size() - 1, lastString);
        //System.out.println("DelLastOfList: " + lastString);
        //System.out.println(userInput);
        return userInput;
    }
    public static boolean isLastStringEmpty(List<String> list) {
        if  (list == null || list.isEmpty()) {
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
    private class CustomListener implements ActionListener {
        /**
         * Invoked when an action occurs.
         *
         * @param e the event to be processed
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getActionCommand().equals("AC")) {
                userInput = new ArrayList<>();
                myView.displayPane.setText("0");
            } else if ((e.getActionCommand().equals("Tip"))) {
                System.out.println(e.getActionCommand());
                TipCalc newWindow = new TipCalc();
                newWindow.setVisible(true);
            } else {
                    if (digit.contains(e.getActionCommand()) || e.getActionCommand().equals(".")) {
                        if (checkLastOfList(userInput)) {
                            String last = userInput.getLast();
                            userInput.removeLast();
                            userInput.add(last + e.getActionCommand());
                        }
                    } else if ((e.getActionCommand().equals("DEL")) && !userInput.isEmpty() ){
                        System.out.println(e.getActionCommand());
                        userInput =  delLastOfList((userInput));
                        boolean isLastEmpty = isLastStringEmpty(userInput);
                        if (isLastEmpty || userInput.getLast().equals("0-")) {
                            userInput.removeLast();
                        }
                    } else {
                        if (!userInput.isEmpty() && !e.getActionCommand().equals("±")) {
                            userInput.add("0" + e.getActionCommand());
                            userInput.add("0");
                        } else  if (userInput.isEmpty() && !e.getActionCommand().equals("±")) {
                            userInput.add("00");
                            userInput.add("0" + e.getActionCommand());
                            userInput.add("0");
                        }
                    }
                    if (e.getActionCommand().equals("±")) {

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
                    }
                    System.out.println(userInput);
                    List<String> result = removeFirst0s(userInput); //remove the temp 0s
                    System.out.println("result: " + result); //log result
                    String textResult = String.join(",", result); //make the list into a string
                    textResult = textResult.replace(",", " "); //make the "," into " " for looks
                    if (textResult.isEmpty()) {
                        myView.displayPane.setText("0"); //update to temp 0
                    } else {
                        myView.displayPane.setText(textResult); //update display
                    }
                    myEngine.evaluateExpression(result);
            }
        }
    }
}

