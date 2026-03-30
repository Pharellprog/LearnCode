package componentesPersonalizados;

import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import java.util.Locale;
import java.util.ResourceBundle;

public class ComponentePersonalizadoPractica extends JPanel {

    private static final long serialVersionUID = 1L;
    private ResourceBundle bundle;

    private JLabel lblTitulo;
    private JLabel lblPorcentaje;
    private JLabel lblDescripcion;
    
    private JLabel lblEjercicio1;
    private JLabel lblEjercicio2;
    private JLabel lblEjercicio3;
    
    
    
    /**
     * Create the panel.
     */
    public ComponentePersonalizadoPractica(Locale locale,String porcentaje) {
        bundle = ResourceBundle.getBundle("etiquetas", locale);
        setLayout(new GridLayout(4, 0, 0, 0));

        lblTitulo = new JLabel(bundle.getString("practica.java.titulo"));
        lblTitulo.setFont(new Font("Times New Roman", Font.PLAIN, 28));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblTitulo);

        lblPorcentaje = new JLabel(porcentaje);
        lblPorcentaje.setForeground(new Color(0, 128, 0));
        lblPorcentaje.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        lblPorcentaje.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblPorcentaje);

        lblDescripcion = new JLabel(bundle.getString("practica.java.descripcion"));
        lblDescripcion.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblDescripcion.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblDescripcion);

        JPanel panelEjercicios = new JPanel();
        add(panelEjercicios);
        panelEjercicios.setLayout(new GridLayout(3, 0, 0, 0));

        lblEjercicio1 = new JLabel(bundle.getString("practica.java.ejercicio1"));
        lblEjercicio1.setForeground(new Color(0, 0, 0));
        lblEjercicio1.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        panelEjercicios.add(lblEjercicio1);

        lblEjercicio2 = new JLabel(bundle.getString("practica.java.ejercicio2"));
        lblEjercicio2.setForeground(new Color(0, 0, 0));
        lblEjercicio2.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        panelEjercicios.add(lblEjercicio2);

        lblEjercicio3 = new JLabel(bundle.getString("practica.java.ejercicio3"));
        lblEjercicio3.setForeground(new Color(0, 0, 0));
        lblEjercicio3.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        panelEjercicios.add(lblEjercicio3);
    }


    //-------------------------------------------------------------------------------------
    
    public JLabel getLblTitulo() {
		return lblTitulo;
	}
	public void setLblTitulo(JLabel lblTitulo) {
		this.lblTitulo = lblTitulo;
	}


	public JLabel getLblPorcentaje() {
		return lblPorcentaje;
	}
	public void setLblPorcentaje(JLabel lblPorcentaje) {
		this.lblPorcentaje = lblPorcentaje;
	}


	public JLabel getLblDescripcion() {
		return lblDescripcion;
	}
	public void setLblDescripcion(JLabel lblDescripcion) {
		this.lblDescripcion = lblDescripcion;
	}
	

	public JLabel getLblEjercicio1() {
		return lblEjercicio1;
	}
	public void setLblEjercicio1(JLabel lblEjercicio1) {
		this.lblEjercicio1 = lblEjercicio1;
	}


	public JLabel getLblEjercicio2() {
		return lblEjercicio2;
	}
	public void setLblEjercicio2(JLabel lblEjercicio2) {
		this.lblEjercicio2 = lblEjercicio2;
	}
	

	public JLabel getLblEjercicio3() {
		return lblEjercicio3;
	}
	public void setLblEjercicio3(JLabel lblEjercicio3) {
		this.lblEjercicio3 = lblEjercicio3;
	}
    
    
    
}
