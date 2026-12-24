import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.*;

public class ShopApp {
    static final CartService cart = new CartService();
    static final Map<String, Product> products = new HashMap<>();
    static OrderStatus status = OrderStatus.NEW;

    static final DefaultTableModel model =
            new DefaultTableModel(new String[]{"Өнім атауы", "Бағасы"}, 0);
    static final JTable table = new JTable(model);
    static final JLabel totalLabel = new JLabel();
    static final JLabel statusLabel = new JLabel();
    static final JComboBox<Integer> discountBox = new JComboBox<>(new Integer[]{0, 5, 10, 15, 20, 30, 50});
    static final JCheckBox fixedBox = new JCheckBox("Қосымша -500 тг", true);

    static void refresh() {
        model.setRowCount(0);
        double sum = 0;
        for (String name : cart.items) {
            Product p = products.get(name);
            model.addRow(new Object[]{p.name, p.price + " " + p.currencyCode});
            sum += p.price.doubleValue();
        }
        int percent = (Integer) discountBox.getSelectedItem();
        double total = sum * (100 - percent) / 100;
        if (fixedBox.isSelected()) {
            total = Math.max(total - 500, 0);
        }
        totalLabel.setText(String.format("Сомасы: %.1f   Жеңілдікпен: %.1f KZT", sum, total));
        statusLabel.setText("Тапсырыс күйі: " + status);
    }

    public static void main(String[] args) {
        JFrame window = new JFrame("Интернет-дүкен себеті");
        JTextField nameField = new JTextField(14);
        JTextField priceField = new JTextField(8);
        JButton add = new JButton("Қосу");
        JButton remove = new JButton("Өшіру");
        JButton next = new JButton("Келесі күй");

        add.addActionListener(e -> {
            String name = nameField.getText().trim();
            try {
                BigDecimal price = new BigDecimal(priceField.getText().trim());
                if (name.isEmpty() || price.signum() <= 0 || products.containsKey(name)) {
                    throw new NumberFormatException();
                }
                products.put(name, new Product(name, price));
                cart.addItem(name);
                nameField.setText("");
                priceField.setText("");
                refresh();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(window, "Жаңа атау және оң баға енгізіңіз.");
            }
        });

        remove.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(window, "Кестеден өнімді таңдаңыз.");
                return;
            }
            String name = (String) model.getValueAt(row, 0);
            cart.removeItem(name);
            products.remove(name);
            refresh();
        });

        next.addActionListener(e -> {
            OrderStatus[] all = OrderStatus.values();
            status = all[(status.ordinal() + 1) % all.length];
            refresh();
        });

        JPanel form = new JPanel();
        form.add(new JLabel("Атауы:"));
        form.add(nameField);
        form.add(new JLabel("Бағасы:"));
        form.add(priceField);
        form.add(add);
        form.add(remove);

        discountBox.setSelectedItem(10);
        discountBox.addActionListener(e -> refresh());
        fixedBox.addActionListener(e -> refresh());

        JPanel discount = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        discount.add(new JLabel("Жеңілдік (%): "));
        discount.add(discountBox);
        discount.add(fixedBox);

        JPanel bottom = new JPanel(new GridLayout(4, 1, 0, 6));
        bottom.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        bottom.add(discount);
        bottom.add(totalLabel);
        bottom.add(statusLabel);
        bottom.add(next);

        window.add(form, BorderLayout.NORTH);
        window.add(new JScrollPane(table), BorderLayout.CENTER);
        window.add(bottom, BorderLayout.SOUTH);
        refresh();
        window.setSize(720, 460);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);
    }
}