import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PizzaOrder {
    private JPanel mainPanel;
    private JTextField nameField;
    private JComboBox<String> sizeBox;
    private JCheckBox pepperoniBox;
    private JCheckBox mushroomBox;
    private JCheckBox onionBox;
    private JButton submitButton;
    private JLabel feedbackLabel;

    public PizzaOrder() {
        sizeBox.addItem("Small");
        sizeBox.addItem("Medium");
        sizeBox.addItem("Large");

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();

                if (name.isEmpty()) {
                    feedbackLabel.setText("Please enter a name!");
                    return;
                }

                String size = (String) sizeBox.getSelectedItem();
                StringBuilder toppings = new StringBuilder();

                if (pepperoniBox.isSelected()) toppings.append("Pepperoni ");
                if (mushroomBox.isSelected()) toppings.append("Mushrooms ");
                if (onionBox.isSelected()) toppings.append("Onions ");

                feedbackLabel.setText("<html>Order for " + name + ": "
                        + size + " pizza with " + toppings.toString() + "</html>");

                nameField.setText("");
                pepperoniBox.setSelected(false);
                mushroomBox.setSelected(false);
                onionBox.setSelected(false);
                sizeBox.setSelectedIndex(0);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pizza Order");
        frame.setContentPane(new PizzaOrder().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
