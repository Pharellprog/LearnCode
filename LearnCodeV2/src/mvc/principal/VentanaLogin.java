package mvc.principal;

import java.awt.*;
import java.util.Locale;
import java.util.ResourceBundle;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class VentanaLogin extends JDialog {

    private static final long serialVersionUID = 1L;

    private JTextField textField;
    private JPasswordField passwordField;
    private ResourceBundle bundle;

    private String usuario;
    private String contraseña;
    private boolean loginCorrecto = false;

    public VentanaLogin(Locale locale) {

        bundle = ResourceBundle.getBundle("idioma", locale);

        setModal(true);
        setTitle("Login");
        setBounds(100, 100, 400, 320);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPanel.setLayout(new BorderLayout(10, 10));
        contentPanel.setBackground(Color.WHITE);
        getContentPane().add(contentPanel, BorderLayout.CENTER);

        JLabel lblTitulo = new JLabel("LEARN CODE");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Cascadia Mono", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(30, 144, 255)); 
        lblTitulo.setBorder(new EmptyBorder(10, 0, 20, 0));
        contentPanel.add(lblTitulo, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 5, 5)); 
        panel.setBackground(Color.WHITE);
        contentPanel.add(panel, BorderLayout.CENTER);

        JLabel lblInicio = new JLabel(bundle.getString("InicioSesion"));
        lblInicio.setFont(new Font("Cascadia Mono", Font.PLAIN, 16));
        lblInicio.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblInicio);

        JLabel lblUsuario = new JLabel(bundle.getString("Usuario"));
        lblUsuario.setFont(new Font("Cascadia Mono", Font.PLAIN, 14));
        panel.add(lblUsuario);

        textField = new JTextField();
        textField.setFont(new Font("Cascadia Mono", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        panel.add(textField);

        JLabel lblContraseña = new JLabel(bundle.getString("Contraseña"));
        lblContraseña.setFont(new Font("Cascadia Mono", Font.PLAIN, 14));
        panel.add(lblContraseña);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Cascadia Mono", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        panel.add(passwordField);

        JButton btnEntrar = new JButton(bundle.getString("Entrar"));
        btnEntrar.setFont(new Font("Cascadia Mono", Font.BOLD, 14));
        btnEntrar.setBackground(new Color(30, 144, 255));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        panel.add(btnEntrar);

        btnEntrar.addActionListener(e -> {
            usuario = textField.getText();
            contraseña = new String(passwordField.getPassword());
            loginCorrecto = true;
            dispose(); 
        });
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public boolean isLoginCorrecto() {
        return loginCorrecto;
    }
}