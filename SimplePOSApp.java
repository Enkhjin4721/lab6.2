import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimplePOSApp {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cards;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimplePOSApp().createAndShowGUI());
    }

    private void createAndShowGUI() {
        frame = new JFrame("Lab 6.2 - Simple POS");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 320);
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        cards.add(createHomePanel(), "HOME");
        cards.add(createProductsPanel(), "PRODUCTS");
        cards.add(createOrderPanel(), "ORDER");
        cards.add(createSettingsPanel(), "SETTINGS");

        frame.getContentPane().add(cards);
        frame.setVisible(true);
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel title = new JLabel("Simple POS / Lab 6.2", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        panel.add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        buttonPanel.add(createNavigationButton("View Products", "PRODUCTS"));
        buttonPanel.add(createNavigationButton("Place Order", "ORDER"));
        buttonPanel.add(createNavigationButton("Settings", "SETTINGS"));
        buttonPanel.add(createExitButton());

        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return panel;
    }

    private JPanel createProductsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel title = new JLabel("Products", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        panel.add(title, BorderLayout.NORTH);

        String[] products = {
            "Coffee - $2.50",
            "Sandwich - $4.00",
            "Water Bottle - $1.50",
            "Chocolate - $1.20"
        };

        JList<String> productList = new JList<>(products);
        productList.setVisibleRowCount(4);
        panel.add(new JScrollPane(productList), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton chooseButton = new JButton("Choose Product");
        chooseButton.addActionListener(e -> {
            String selected = productList.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(frame, "Please select a product first.", "No selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            System.out.println("Selected product: " + selected);
            JOptionPane.showMessageDialog(frame, "You selected: " + selected, "Product Selected", JOptionPane.INFORMATION_MESSAGE);
        });
        bottom.add(chooseButton);
        bottom.add(createBackButton());
        panel.add(bottom, BorderLayout.SOUTH);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel title = new JLabel("Place Order", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        panel.add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(3, 1, 5, 5));
        buttons.add(createOrderButton("Order Coffee", "Coffee"));
        buttons.add(createOrderButton("Order Sandwich", "Sandwich"));
        buttons.add(createOrderButton("Order Water", "Water"));
        panel.add(buttons, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(createBackButton());
        panel.add(bottom, BorderLayout.SOUTH);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    private JPanel createSettingsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel title = new JLabel("Settings", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        panel.add(title, BorderLayout.NORTH);

        JCheckBox soundCheck = new JCheckBox("Enable sound");
        JCheckBox darkModeCheck = new JCheckBox("Use dark mode interface");
        JPanel center = new JPanel(new GridLayout(2, 1, 5, 5));
        center.add(soundCheck);
        center.add(darkModeCheck);
        panel.add(center, BorderLayout.CENTER);

        JButton saveButton = new JButton("Save Settings");
        saveButton.addActionListener(e -> {
            System.out.println("Settings saved: sound=" + soundCheck.isSelected() + ", darkMode=" + darkModeCheck.isSelected());
            JOptionPane.showMessageDialog(frame, "Settings saved to console.", "Saved", JOptionPane.INFORMATION_MESSAGE);
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottom.add(saveButton);
        bottom.add(createBackButton());
        panel.add(bottom, BorderLayout.SOUTH);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    private JButton createNavigationButton(String text, String cardName) {
        JButton button = new JButton(text);
        button.addActionListener(e -> cardLayout.show(cards, cardName));
        return button;
    }

    private JButton createOrderButton(String buttonText, String itemName) {
        JButton button = new JButton(buttonText);
        button.addActionListener(e -> {
            System.out.println("Order selected: " + itemName);
            JOptionPane.showMessageDialog(frame, itemName + " added to order.", "Order", JOptionPane.INFORMATION_MESSAGE);
        });
        return button;
    }

    private JButton createBackButton() {
        JButton button = new JButton("Back");
        button.addActionListener(e -> cardLayout.show(cards, "HOME"));
        return button;
    }

    private JButton createExitButton() {
        JButton button = new JButton("Exit");
        button.addActionListener(e -> System.exit(0));
        return button;
    }
}
