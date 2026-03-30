package componentesPersonalizados;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.util.Locale;
import java.util.ResourceBundle;

public class ComponentePersonalizadoSintaxis extends JPanel {

    private static final long serialVersionUID = 1L;
    private ResourceBundle bundle;

    private JLabel lblTitulo;
    private JTextArea txtContenido;

    public ComponentePersonalizadoSintaxis(Locale locale, String lenguaje) {

        bundle = ResourceBundle.getBundle("etiquetas", locale);
        setLayout(new BorderLayout(0, 0));

        lblTitulo = new JLabel(
                bundle.getString("sintaxis." + lenguaje + ".titulo")
        );
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Times New Roman", Font.BOLD, 18));
        add(lblTitulo, BorderLayout.NORTH);

        txtContenido = new JTextArea();
        txtContenido.setEditable(false);
        txtContenido.setLineWrap(true);          
        txtContenido.setWrapStyleWord(true);   

        txtContenido.setText(
                bundle.getString("sintaxis." + lenguaje + ".contenido").replace("\\n", "\n")
        );

        JScrollPane scrollPane = new JScrollPane(txtContenido);
        add(scrollPane, BorderLayout.CENTER);
    }

    public JLabel getLblTitulo() {
        return lblTitulo;
    }

    public JTextArea getTxtContenido() {
        return txtContenido;
    }
}