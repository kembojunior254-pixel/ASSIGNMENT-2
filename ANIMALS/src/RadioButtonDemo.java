import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame {
    private JLabel imageLabel;
    private ButtonGroup group;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel for radio buttons
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(5, 1));

        // Radio button options
        String[] pets = {"Bird", "Cat", "Dog", "Rabbit", "Pig"};
        group = new ButtonGroup();

        for (String pet : pets) {
            JRadioButton rb = new JRadioButton(pet);
            rb.addActionListener(new PetSelectionHandler());
            group.add(rb);
            radioPanel.add(rb);

            // Default selection
            if (pet.equals("Pig")) {
                rb.setSelected(true);
            }
        }

        add(radioPanel, BorderLayout.WEST);

        // Image label
        imageLabel = new JLabel();
        add(imageLabel, BorderLayout.CENTER);

        // Show default image
        updateImage("Pig");

        pack();
        setSize(400, 300);
        setVisible(true);
    }

    private void updateImage(String pet) {
        // Load image from file (ensure images are in project folder)
        ImageIcon icon = new ImageIcon(pet.toLowerCase() + ".png");
        imageLabel.setIcon(icon);

        // Show message box
        JOptionPane.showMessageDialog(this, "You selected: " + pet);
    }

    private class PetSelectionHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            JRadioButton rb = (JRadioButton) e.getSource();
            updateImage(rb.getText());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RadioButtonDemo());
    }
}
