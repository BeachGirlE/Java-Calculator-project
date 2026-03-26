import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class CalculatorController {
    private CalculatorView myView;
    private CalculatorEngine myEngine;
    private CustomListener myListener;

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
        if (userInput.size() == 0) {
            userInput.add("0");
            return true;
        }
        String lastString = userInput.get(userInput.size() - 1);
        char lastChar = lastString.charAt(lastString.length() - 1);
        return Character.isDigit(lastChar);
    }
    public static List<String> removeFirst0s(List<String> userInput) {
        if (userInput == null) {
            return null;
        }
        List<String> result = new ArrayList<>(userInput);
        for (int i = 0; i < result.size(); i++) {
            if (result.get(i).charAt(0) == '0') {
                result.set(i, result.get(i).substring(1));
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

            if (digit.contains(e.getActionCommand())) {
                if (checkLastOfList(userInput)) {
                    String last = userInput.getLast();
                    userInput.removeLast();
                    userInput.add(last + e.getActionCommand());
                }
            } else {
                userInput.add(e.getActionCommand());
                userInput.add("0");
            }
            System.out.println(userInput);
            List<String> result = removeFirst0s(userInput); //remove the temp 0s
            System.out.println(result); //log result
            String textResult = String.join(",", result); //make the list into a string
            textResult = textResult.replace(",", " "); //make the "," into " " for looks
            myView.displayPane.setText(textResult); //update display
        }
    }
}

