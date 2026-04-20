import javax.swing.*;
import java.awt.*;
//import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * TODO
 * - Extend the view to include the converter
 * - Extend to incorporate different views for scientific, converter, & other
 * calculator features
 * */
public class ConverterDisplay extends JPanel {

    private ActionListener btnLstnr;
    public JPanel convPanel, btnPanel, mainPanel;
    public JTextPane displayPane;
    private JScrollPane scrollPane;
    public String equalSign = new String("=");
    private String[] ConvBtnTextArray = {"DEL","AC","Simple","°C -> °F","°F -> °C","7","8","9",
            "In -> Ft","Ft -> In", "4","5","6","Ft -> M","M -> Ft","1","2","3","M -> Mi","Mi -> M",".","0","History","Mi -> Ft", "Ft -> Mi"};

    /**
     * Boilerplate constructor to create view
     * */

    public ConverterDisplay() {

        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });

//        setTitle("Calculator");
//        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
        setSize(500, 520);
    }


    /**
     * Custom constructor.
     * Can be modified anyway you see fit.
     * You can also change the parameters as you see fit.
     * */
    public ConverterDisplay (int width, int height){
        setSize(width, height);
    }

    public void setButtonListener(ActionListener lstnr){
        btnLstnr = lstnr;
    }

    private void addComponentsToPane(){

        mainPanel = new JPanel(new CardLayout());
        // Create main panel to contain display & buttons
        convPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        /* === ROW 0: TEXT FIELD FOR CALCULATOR === */
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridheight = 3;
        gbc.weightx = 1;
        gbc.weighty = 1;

        //Create a text pane to act as a display for the calculator
        displayPane = new JTextPane();
        displayPane.setText("0"); //temp 0 like a normal calculator
        displayPane.setFont(new Font("Arial", Font.PLAIN, 40));
        displayPane.setEditable(false); //changed from true too false to prevent free typing
        displayPane.setOpaque(false);
        displayPane.setBackground(Color.BLACK);
        displayPane.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);

        scrollPane = new JScrollPane(displayPane);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        convPanel.add(scrollPane, gbc);

        // Create an empty label for spacing purposes
        JLabel lblNewLabel = new JLabel();
        convPanel.add(lblNewLabel, gbc);

        /* === ROW 2: Button Pad === */
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridheight = 3;
        gbc.weightx = 1.0;
        gbc.weighty = 1.05;

        // Create button grid and add buttons
        btnPanel = new JPanel(new GridLayout(5,6,0,0));
        for (String text : ConvBtnTextArray) {
            JButton button = new JButton(text);
            button.addActionListener(btnLstnr);
            btnPanel.add(button);
        }
        convPanel.add(btnPanel, gbc);
        //convPanel.setVisible(true);
        //mainPanel.add(convPanel, "Converter");

        add(convPanel, BorderLayout.CENTER);
    }

    public void createAndShowGUI(){
        addComponentsToPane();
    }

    /* Main method to run and view boilerplate code */
//    public static void main(String[] args) {
//
//        // create JFrame to test how the Panel works
//        JFrame testFrame = new JFrame();
//
//        // creates an object from CUstom JPanel class
//        ConverterDisplay display = new ConverterDisplay();
//
//        // initialize frame and add the JPanel to the frame
//        testFrame.add(display);
//        testFrame.setSize(400,300);
//
//    }
}
