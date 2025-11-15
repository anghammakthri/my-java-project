package presentation;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {
    JLabel log = new JLabel("Login Page", SwingConstants.CENTER);
    JLabel user = new JLabel("Username");
    JTextField username = new JTextField(15);
    JLabel pass = new JLabel("Password");
    JTextField mdp = new JTextField(15);

    JButton Connect = new JButton("Connect");

    JPanel p1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    JPanel p2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    JPanel p3 = new JPanel();

    public Login() {
        super("Login Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setSize(350, 250);
        setResizable(false);
        log.setFont(new Font("Arial", Font.BOLD, 18));
        log.setForeground(new Color(0, 102, 204));
        log.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p1.add(user);
        p1.add(username);
        p2.add(pass);
        p2.add(mdp);
        p3.setLayout(new BoxLayout(p3, BoxLayout.Y_AXIS));
        p3.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        p3.add(p1);
        p3.add(p2);
        p3.add(Box.createRigidArea(new Dimension(0, 10)));
        p3.add(Connect);
        add(log, BorderLayout.NORTH);
        add(p3, BorderLayout.CENTER);
        Connect.setFocusPainted(false);
        Connect.setBackground(new Color(0, 153, 255));
        Connect.setForeground(Color.WHITE);
        Connect.setFont(new Font("Arial", Font.BOLD, 12));
        Connect.addActionListener(e -> {
            if (username.getText().equals("tech") && mdp.getText().equals("1234")) {
                dispose();
                new Main();
            } else {
                JOptionPane.showMessageDialog(this, "Username or password is not correct", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
