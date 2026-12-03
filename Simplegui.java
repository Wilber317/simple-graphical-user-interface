import javax.swing.*;
import java.awt.*;


public class Simplegui extends JFrame {

private JTextField display;
private JButton GRR;

public Simplegui() {

    setTitle(" My Simple Graphical User Interface ");

    setSize(800, 800);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setLayout(new BorderLayout());

    setLocationRelativeTo(null);

    JPanel buttonPanel = new JPanel();

    buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

    GRR = new JButton("BUTTON");

    buttonPanel.add(GRR);

    display = new JTextField ();
    display.setFont(new Font("Arial", Font.BOLD, 24));
    display.setHorizontalAlignment(JTextField.RIGHT);
    display.setEditable(false); // User cannot type directly
    display.setBackground(Color.WHITE);
    display.setForeground(Color.BLACK);
    display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    add(buttonPanel, BorderLayout.CENTER);
    
    add(display, BorderLayout.NORTH);

    setVisible(true);

}
    public static void main(String[] args) {

        // Run the GUI on the Event Dispatch Thread (Best Practice)

        SwingUtilities.invokeLater(() -> new Simplegui());
    }
}
