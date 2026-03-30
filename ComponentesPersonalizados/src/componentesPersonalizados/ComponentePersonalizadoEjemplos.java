package componentesPersonalizados;

import javax.swing.JPanel;
import java.awt.GridLayout;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;

public class ComponentePersonalizadoEjemplos extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private JLabel lblTituloEjemplos;
	private JLabel labelEjemplo1;
	private JLabel labelEjemplo2;
	private JLabel labelEjemplo3;
	private ResourceBundle bundle;
	
	/**
	 * Create the panel.
	 */
	public ComponentePersonalizadoEjemplos(Locale locale) {
        bundle = ResourceBundle.getBundle("etiquetas", locale);
		setLayout(new GridLayout(4, 0, 0, 0));
		
		lblTituloEjemplos = new JLabel(bundle.getString("ejemplos.titulo"));
		lblTituloEjemplos.setFont(new Font("Times New Roman", Font.PLAIN, 24));
		lblTituloEjemplos.setHorizontalAlignment(SwingConstants.CENTER);
		add(lblTituloEjemplos);
		
		labelEjemplo1 = new JLabel(bundle.getString("ejemplos.ejemplo1"));
		labelEjemplo1.setForeground(new Color(0, 128, 64));
		labelEjemplo1.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		add(labelEjemplo1);
		
		labelEjemplo2 = new JLabel(bundle.getString("ejemplos.ejemplo2"));
		labelEjemplo2.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		labelEjemplo2.setForeground(new Color(0, 0, 255));
		add(labelEjemplo2);
		
		labelEjemplo3 = new JLabel(bundle.getString("ejemplos.ejemplo3"));
		labelEjemplo3.setForeground(new Color(64, 0, 0));
		labelEjemplo3.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		add(labelEjemplo3);

	}

	
	//--------------------------------------------------------------
	
	public JLabel getLblTituloEjemplos() {
		return lblTituloEjemplos;
	}
	public void setLblTituloEjemplos(JLabel lblTituloEjemplos) {
		this.lblTituloEjemplos = lblTituloEjemplos;
	}

	public JLabel getLabelEjemplo1() {
		return labelEjemplo1;
	}
	public void setLabelEjemplo1(JLabel labelEjemplo1) {
		this.labelEjemplo1 = labelEjemplo1;
	}

	public JLabel getLabelEjemplo2() {
		return labelEjemplo2;
	}
	public void setLabelEjemplo2(JLabel labelEjemplo2) {
		this.labelEjemplo2 = labelEjemplo2;
	}

	public JLabel getLabelEjemplo3() {
		return labelEjemplo3;
	}
	public void setLabelEjemplo3(JLabel labelEjemplo3) {
		this.labelEjemplo3 = labelEjemplo3;
	}
	
	
}
