package componentesPersonalizados;

import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.util.Locale;
import java.util.ResourceBundle;

public class ComponentePersonalizadoIntroduccion extends JPanel {

    private static final long serialVersionUID = 1L;
    private ResourceBundle bundle;
    
    private JLabel lblTitulo;
    private JLabel lblDescripcion;
    private JLabel lblClasificacion;
    
    private JLabel lblLenguaje1;
    private JLabel lblLenguaje2;
    private JLabel lblLenguaje3;
    private JLabel lblLenguaje4;
    private JLabel lblLenguaje5;


    /**
     * Create the panel.
     */
    public ComponentePersonalizadoIntroduccion(Locale locale) {
        bundle = ResourceBundle.getBundle("etiquetas", locale);

        setLayout(new GridLayout(8, 1, 0, 0));

        lblTitulo = new JLabel(bundle.getString("introduccion.titulo"));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Times New Roman", Font.PLAIN, 28));
        add(lblTitulo);

        lblDescripcion = new JLabel(bundle.getString("introduccion.descripcion").replace("\\n","\n"));
        lblDescripcion.setHorizontalAlignment(SwingConstants.CENTER);
        lblDescripcion.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblDescripcion);

        lblClasificacion = new JLabel(bundle.getString("introduccion.clasificacion"));
        lblClasificacion.setHorizontalAlignment(SwingConstants.LEFT);
        lblClasificacion.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblClasificacion);

        lblLenguaje1 = new JLabel(bundle.getString("introduccion.lenguaje1"));
        lblLenguaje1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblLenguaje1);

        lblLenguaje2 = new JLabel(bundle.getString("introduccion.lenguaje2"));
        lblLenguaje2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblLenguaje2);

        lblLenguaje3 = new JLabel(bundle.getString("introduccion.lenguaje3"));
        lblLenguaje3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblLenguaje3);

        lblLenguaje4 = new JLabel(bundle.getString("introduccion.lenguaje4"));
        lblLenguaje4.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblLenguaje4);

        lblLenguaje5 = new JLabel(bundle.getString("introduccion.lenguaje5"));
        lblLenguaje5.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        add(lblLenguaje5);
    }


	
    //---------------------------------------
    
    public JLabel getLblTitulo() {
		return lblTitulo;
	}
	public void setLblTitulo(JLabel lblTitulo) {
		this.lblTitulo = lblTitulo;
	}
	
	
	public JLabel getLblDescripcion() {
		return lblDescripcion;
	}
	public void setLblDescripcion(JLabel lblDescripcion) {
		this.lblDescripcion = lblDescripcion;
	}
	
	
	public JLabel getLblClasificacion() {
		return lblClasificacion;
	}
	public void setLblClasificacion(JLabel lblClasificacion) {
		this.lblClasificacion = lblClasificacion;
	}
	
	
	public JLabel getLblLenguaje1() {
		return lblLenguaje1;
	}
	public void setLblLenguaje1(JLabel lblLenguaje1) {
		this.lblLenguaje1 = lblLenguaje1;
	}
	
	
	public JLabel getLblLenguaje2() {
		return lblLenguaje2;
	}
	public void setLblLenguaje2(JLabel lblLenguaje2) {
		this.lblLenguaje2 = lblLenguaje2;
	}
	
	
	public JLabel getLblLenguaje3() {
		return lblLenguaje3;
	}
	public void setLblLenguaje3(JLabel lblLenguaje3) {
		this.lblLenguaje3 = lblLenguaje3;
	}
	
	public JLabel getLblLenguaje4() {
		return lblLenguaje4;
	}
	public void setLblLenguaje4(JLabel lblLenguaje4) {
		this.lblLenguaje4 = lblLenguaje4;
	}

	public JLabel getLblLenguaje5() {
		return lblLenguaje5;
	}
	public void setLblLenguaje5(JLabel lblLenguaje5) {
		this.lblLenguaje5 = lblLenguaje5;
	}
    
}
