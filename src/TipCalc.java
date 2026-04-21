import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TipCalc extends JPanel {

    private ActionListener listener;
    public JTextField billField, tipPercentField;
    public JTextArea resultArea;
    public JPanel btnPanel, mainPanel;
    public CardLayout cl;
    public CalculatorView myView;
    public History newWindow;

    public enum InputMode {BILL, TIP}

    private InputMode mode = InputMode.BILL;

    private String[] btnTextArray = {
            "Bill", "Tip", "DEL", "AC",
            "7", "8", "9", "History",
            "4", "5", "6", "Calculator",
            "1", "2", "3", ":)",
            ".", "0", "="
    };


    public TipCalc() {
//        this.listener = listener;
//        buildUI();
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });

        setVisible(true);
        setSize(500, 520);
    }

    public void setButtonListener(ActionListener lstnr){
        listener = lstnr;
    }

    private void addComponentsToPane() {
        mainPanel = new JPanel(new CardLayout());

        setLayout(new BorderLayout());

        resultArea = new JTextArea("Tip Calculator");
        resultArea.setFont(new Font("Arial", Font.PLAIN, 42));
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultScroll.setPreferredSize(new Dimension(400, 160));

        add(resultScroll, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));

        JLabel billLabel = new JLabel("Bill Amount:");
        JLabel tipLabel = new JLabel("Tip %:");

        billField = new JTextField();
        billField.setEditable(false);
        tipPercentField = new JTextField();
        tipPercentField.setEditable(false);

        inputPanel.add(billLabel);
        inputPanel.add(billField);
        inputPanel.add(tipLabel);
        inputPanel.add(tipPercentField);

        inputPanel.setPreferredSize(new Dimension(400, 70));

        centerPanel.add(inputPanel, BorderLayout.NORTH);

        btnPanel = new JPanel(new GridLayout(5, 4, 5, 5));

        for (String text : btnTextArray) {
            JButton button = new JButton(text);
            button.setActionCommand(text);

            button.addActionListener(e -> handleButton(e.getActionCommand()));

            btnPanel.add(button);
        }

        JPanel buttonWrapper = new JPanel(new BorderLayout());
        buttonWrapper.add(btnPanel, BorderLayout.CENTER);
        buttonWrapper.setPreferredSize(new Dimension(400, 320));

        centerPanel.add(buttonWrapper, BorderLayout.CENTER);

        mainPanel.add(centerPanel, "Tip");
        add(mainPanel, BorderLayout.CENTER);
    }
    private void handleButton(String cmd) {

        switch (cmd) {

            case "Bill":
                mode = InputMode.BILL;
                resultArea.setText("Typing: BILL");
                return;

            case "Tip":
                mode = InputMode.TIP;
                resultArea.setText("Typing: TIP %");
                return;

            case "DEL":
                if (mode == InputMode.BILL) {
                    String text = billField.getText();
                    if (text.length() > 0) {
                        billField.setText(text.substring(0, text.length() - 1));
                    }
                } else {
                    String text = tipPercentField.getText();
                    if (text.length() > 0) {
                        tipPercentField.setText(text.substring(0, text.length() - 1));
                    }
                }
                return;

            case "AC":
                billField.setText("");
                tipPercentField.setText("");
                resultArea.setText("Cleared");
                return;

            case "=":
                calculateTip();
                return;

            case "Calculator":
                cl = (CardLayout) myView.mainPanel.getLayout();
                cl.show(myView.mainPanel, "Calculator");
                return;
            case "History":
                newWindow.setVisible(true);
                return;
            case ":)":
                int happiness = (int) (Math.random() * 501);
                System.out.println(happiness);
                billField.setText(String.valueOf(happiness));
                return;
            default:
                appendToActiveField(cmd);
        }
    }
    private void appendToActiveField(String value) {

        if (mode == InputMode.BILL) {
            billField.setText(billField.getText() + value);
        } else {
            tipPercentField.setText(tipPercentField.getText() + value);
        }
    }

    private void calculateTip() {

        try {
            double bill = Double.parseDouble(billField.getText());
            double tip = Double.parseDouble(tipPercentField.getText());

            double tipAmount = bill * (tip / 100.0);
            double total = bill + tipAmount;

            resultArea.setText(
                    "Tip: " + (String.format("%.2f", tipAmount)) + "\nTotal: " + (String.format("%.2f", total))
            );

            String resultString = "Bill: " + (String.format("%.2f", bill)) + ", Tip%: " + (String.format("%.2f", tip)) + " => Tip: " + (String.format("%.2f", tipAmount)) + " Total: " + (String.format("%.2f", total));
            newWindow.historyArea.setText(newWindow.historyArea.getText() + "\n" + resultString);

        } catch (Exception e) {
            System.out.println(e);
            resultArea.setText("Invalid input");
        }
    }

    public void createAndShowGUI(){
        addComponentsToPane();
    }

    /* Main method to run and view boilerplate code */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorView myCalculatorView = new CalculatorView();
        });
    }

    // =========================
    // GETTERS
    // =========================
    public String getBill() {
        return billField.getText();
    }

    public String getTipPercent() {
        return tipPercentField.getText();
    }

    public void setResult(String text) {
        resultArea.setText(text);
    }
}