import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

class RoundedButton extends JButton {
    private int arc = 20;

    public RoundedButton(String text) {
        super(text);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setForeground(Color.WHITE);
        setFont(new Font("Arial", Font.BOLD, 16));
        setBackground(new Color(100, 149, 237));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);

        super.paintComponent(g2);
        g2.dispose();
    }
}

class RoundedTextField extends JTextField {
    private int arc = 20;

    public RoundedTextField(int columns) {
        super(columns);
        setOpaque(false);
        setFont(new Font("Arial", Font.PLAIN, 18));
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(0, 0, 0, 30));
        g2.fillRoundRect(3, 3, getWidth() - 1, getHeight() - 1, arc, arc);

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, arc, arc);

        super.paintComponent(g2);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.GRAY);
        g2.drawRoundRect(0, 0, getWidth() - 3, getHeight() - 3, arc, arc);
        g2.dispose();
    }
}

public class BankBalanceApp extends JFrame {
    private JLabel balanceLabel;
    private JTextField amountField;
    private JLabel messageLabel;
    private double balance;

    public BankBalanceApp(double startingBalance) {
        this.balance = startingBalance;

        setTitle("Bank Balance Application");
        setSize(500, 380); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);

        
        balanceLabel = new JLabel("Balance: $" + balance);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 20));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(balanceLabel, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(new JLabel("Enter Amount:"), gbc);

        amountField = new RoundedTextField(12);
        gbc.gridx = 1;
        panel.add(amountField, gbc);

        RoundedButton depositButton = new RoundedButton("Deposit");
        RoundedButton withdrawButton = new RoundedButton("Withdraw");
        RoundedButton exitButton = new RoundedButton("Exit");

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(depositButton, gbc);
        gbc.gridx = 1;
        panel.add(withdrawButton, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(exitButton, gbc);

        messageLabel = new JLabel("Welcome! Starting balance: $" + balance);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        messageLabel.setForeground(Color.BLUE);

        gbc.gridy = 4;
        panel.add(messageLabel, gbc);

        depositButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    if (amount > 0) {
                        balance += amount;
                        updateBalance();
                        messageLabel.setText("Deposited $" + amount + ". New Balance: $" + balance);
                        messageLabel.setForeground(new Color(0, 128, 0));
                    } else {
                        messageLabel.setText("Enter a positive amount.");
                        messageLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Invalid input! Enter numbers only.");
                    messageLabel.setForeground(Color.RED);
                }
            }
        });

        withdrawButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    if (amount > 0 && amount <= balance) {
                        balance -= amount;
                        updateBalance();
                        messageLabel.setText("Withdrew $" + amount + ". New Balance: $" + balance);
                        messageLabel.setForeground(new Color(0, 128, 0));
                    } else if (amount > balance) {
                        messageLabel.setText("Insufficient funds!");
                        messageLabel.setForeground(Color.RED);
                    } else {
                        messageLabel.setText("Enter a positive amount.");
                        messageLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
                    messageLabel.setText("Invalid input! Enter numbers only.");
                    messageLabel.setForeground(Color.RED);
                }
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        "Final Balance: $" + balance + "\nThank you for using the app!");
                System.exit(0);
            }
        });

        add(panel);
        setVisible(true);
    }

    private void updateBalance() {
        balanceLabel.setText("Balance: $" + balance);
        amountField.setText("");
    }

    public static void main(String[] args) {
        
        double startingBalance = 0;
        boolean validInput = false;

        while (!validInput) {
            String input = JOptionPane.showInputDialog(null,
                    "Enter your starting balance:", "Starting Balance",
                    JOptionPane.PLAIN_MESSAGE);

            if (input == null) {
                System.exit(0); 
            }

            try {
                startingBalance = Double.parseDouble(input);
                if (startingBalance >= 0) {
                    validInput = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Balance cannot be negative!");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid number, try again.");
            }
        }

        double finalBalance = startingBalance;
        SwingUtilities.invokeLater(() -> new BankBalanceApp(finalBalance));
    }
}
