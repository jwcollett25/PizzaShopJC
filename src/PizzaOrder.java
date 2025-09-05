import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// Jake Collett PIZZA
public class PizzaOrder {
    private JPanel mainPanel;
    private JTextField nameField;
    private JComboBox<String> sizeBox;
    private JLabel titleLabel;
    private JCheckBox pepperoniCheckBox;
    private JCheckBox mushroomBox;
    private JCheckBox onionBox;
    private JButton addToCartButton;
    private JTextArea cartArea;
    private JLabel totalLabel;


    private JPanel toppingPanel;

    private double total = 0.0;

    public PizzaOrder() {

        mainPanel.setLayout(new BorderLayout(10, 10));


        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);


        JScrollPane scrollPane = new JScrollPane(cartArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        toppingPanel.setLayout(new BoxLayout(toppingPanel, BoxLayout.Y_AXIS));
        toppingPanel.setBorder(BorderFactory.createTitledBorder("Toppings"));
        toppingPanel.add(pepperoniCheckBox);
        toppingPanel.add(mushroomBox);
        toppingPanel.add(onionBox);
        mainPanel.add(toppingPanel, BorderLayout.EAST);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Order Info"));
        leftPanel.add(new JLabel("Name:"));
        leftPanel.add(nameField);
        leftPanel.add(new JLabel("Size:"));
        leftPanel.add(sizeBox);
        mainPanel.add(leftPanel, BorderLayout.WEST);


        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(addToCartButton);
        bottomPanel.add(totalLabel);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String size = (String) sizeBox.getSelectedItem();

                double price = 0;
                if ("Small".equals(size)) price = 8.0;
                else if ("Medium".equals(size)) price = 10.0;
                else if ("Large".equals(size)) price = 12.0;

                StringBuilder toppings = new StringBuilder();
                if (pepperoniCheckBox.isSelected()) {
                    toppings.append("Pepperoni ");
                    price += 1.5;
                }
                if (mushroomBox.isSelected()) {
                    toppings.append("Mushroom ");
                    price += 1.0;
                }
                if (onionBox.isSelected()) {
                    toppings.append("Onions ");
                    price += 1.0;
                }

                cartArea.append(name + " ordered a " + size + " pizza with " +
                        (toppings.length() > 0 ? toppings : "no toppings") +
                        " - $" + price + "\n");

                total += price;
                totalLabel.setText("Total: $" + total);
            }
        });
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pizza Shop");
        PizzaOrder pizzaOrder = new PizzaOrder();
        frame.setContentPane(pizzaOrder.getMainPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setVisible(true);
    }
}
