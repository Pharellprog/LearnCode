package componentesPersonalizados;

import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import javax.swing.JScrollPane; // <-- importamos JScrollPane
import java.util.Locale;
import java.util.ResourceBundle;

public class ComponentePersonalizadoParaEjemplo extends JPanel {

    private static final long serialVersionUID = 1L;
    private ResourceBundle bundle;

    private JLabel lblTitulo;
    private JTextArea txtCodigo;

    /**
     * Create the panel.
     */
    public ComponentePersonalizadoParaEjemplo(Locale locale, String lenguaje, String nombreEjemplo) {
        bundle = ResourceBundle.getBundle("etiquetas", locale);

        setLayout(new GridLayout(0, 1, 0, 0));

        JPanel panel = new JPanel();
        add(panel);
        panel.setLayout(new GridLayout(0, 1, 0, 0));

        lblTitulo = new JLabel(bundle.getString("ejemplo."+ nombreEjemplo + ".titulo." + lenguaje));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Times New Roman", Font.PLAIN, 24));
        panel.add(lblTitulo);

        txtCodigo = new JTextArea();
        txtCodigo.setEditable(false);
        txtCodigo.setFont(new Font("Monospaced", Font.PLAIN, 14)); // fuente monoespaciada para código
        txtCodigo.setText(bundle.getString("ejemplo."+ nombreEjemplo + ".codigo." + lenguaje).replace("\\n", "\n"));

        JScrollPane scrollCodigo = new JScrollPane(txtCodigo);
        scrollCodigo.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollCodigo.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        panel.add(scrollCodigo);
    }

    //-------------------------------------

    public JLabel getLblTitulo() {
        return lblTitulo;
    }
    public void setLblTitulo(JLabel lblTitulo) {
        this.lblTitulo = lblTitulo;
    }

    public JTextArea getTxtCodigo() {
        return txtCodigo;
    }
    public void setTxtCodigo(JTextArea txtCodigo) {
        this.txtCodigo = txtCodigo;
    }
}