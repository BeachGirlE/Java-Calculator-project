import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class History extends JFrame {
    JPanel historyPanel;
    JScrollPane historyScroll;
    JTextArea historyArea;

    public History() {

        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });

        setTitle("History");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Center the new window

        JLabel label = new JLabel("Most recent equation: ", SwingConstants.LEFT);
        getContentPane().add(label, BorderLayout.NORTH);


    }
    private void addComponentsToPane(){
        // Create main panel to contain display & buttons
        historyPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridheight = 3;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;

        //Create a text pane to act as a display for the calculator
        historyScroll = new JScrollPane();
        historyScroll.setFont(new Font("Arial", Font.PLAIN, 40));
        historyScroll.setOpaque(false);
        historyScroll.setBackground(Color.BLACK);
        historyScroll.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setLineWrap(true);
        historyScroll = new JScrollPane(historyArea);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 1;
        gbc.weighty = 4;
        gbc.gridwidth = 0;
        gbc.gridheight = 4;

        historyScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        historyPanel.add(historyScroll, gbc);

        // Create an empty label for spacing purposes
        JLabel lblNewLabel = new JLabel();
        historyPanel.add(lblNewLabel, gbc);

        /* === ROW 2: Button Pad === */
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridheight = 3;
        gbc.weightx = 1.0;
        gbc.weighty = 1.05;


        add(historyPanel);
    }

    public void createAndShowGUI(){
        addComponentsToPane();
    }
}
