import javax.swing.*;
import java.awt.*;

public class TipCalc extends JFrame {
    public TipCalc() {
        setTitle("Secondary Window");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Center the new window

        JLabel label = new JLabel("Tip Converter", SwingConstants.CENTER);
        getContentPane().add(label, BorderLayout.CENTER);


    }
}
