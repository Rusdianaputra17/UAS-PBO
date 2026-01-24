package view;

import controller.AdminController;
import model.Admin;

import javax.swing.*;

public class FormLogin extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;
    AdminController controller = new AdminController();
    public static Admin sessionAdmin; 

    public FormLogin() {
        setTitle("Login Admin");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel l1 = new JLabel("Username");
        JLabel l2 = new JLabel("Password");
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        btnLogin = new JButton("Login");

        l1.setBounds(20, 20, 80, 25);
        txtUsername.setBounds(110, 20, 150, 25);
        l2.setBounds(20, 60, 80, 25);
        txtPassword.setBounds(110, 60, 150, 25);
        btnLogin.setBounds(110, 100, 80, 30);

        add(l1); add(txtUsername);
        add(l2); add(txtPassword);
        add(btnLogin);

        btnLogin.addActionListener(e -> doLogin());
    }

    void doLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        Admin admin = controller.login(username, password);
        if (admin != null) {
            sessionAdmin = admin; 
            JOptionPane.showMessageDialog(this, "Login berhasil! Selamat datang " + admin.getUsername());
            new view.FormBarang().setVisible(true);
            dispose(); 
        } else {
            JOptionPane.showMessageDialog(this, "Login gagal! Username atau password salah.");
        }
    }
}
