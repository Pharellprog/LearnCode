package mvc.principal;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import componentesPersonalizados.ComponentePersonalizadoIntroduccion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import java.util.Locale;
import java.util.ResourceBundle;
import java.awt.Color;
import java.awt.Cursor;
import java.io.File;
import java.net.URL;
import javax.swing.JTextField;
import javax.swing.JTextArea;


/** 
 * 	Esta clase es el JFrame de la ventana principal.
 */
public class VentanaInicioMenus extends JFrame {

	private static final long serialVersionUID = 1L;
	JPanel contentPane;
	
	String lenguaje = "java";
	Locale locale;
	ResourceBundle bundle;
	
	JButton btnGenerarInforme;
	JButton btnSintaxis;
	JButton btnEjemplos;
	JButton btnPractica;
	JButton btnCerrarSesion;
	JTextArea txtrUsuarioActual;
	JButton btnIngles;
	JButton btnEspañol;
	JButton btnFrances;
	JButton botonUsuario;
	JPanel panel_2;       
	JPanel leftMenuPanel;
	boolean menuAbierto = true;
	JButton botonMenu;
	JLabel lblDocumentacion;
	JButton btnJava;
	JButton btnPython;
	final int MENU_ANCHO = 160;
	final int MENU_MIN = 40;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaInicioMenus frame = new VentanaInicioMenus();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaInicioMenus() {
	    locale = new Locale("es", "ES");

	    // Cargar ResourceBundle
	    File resDir = new File("Res");
	    try {
	        if (resDir.exists()) {
	            URL[] urls = {resDir.toURI().toURL()};
	            ClassLoader loader = new java.net.URLClassLoader(urls, Thread.currentThread().getContextClassLoader());
	            bundle = ResourceBundle.getBundle("idioma", locale, loader);
	        } else {
	            bundle = ResourceBundle.getBundle("idioma", locale);
	        }
	    } catch (Exception e) {
	        bundle = ResourceBundle.getBundle("idioma", locale);
	    }

	    setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaInicioMenus.class.getResource("/imagenes/iconoApp.png")));
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setBounds(100, 100, 800, 450);

	    contentPane = new JPanel();
	    contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	    contentPane.setLayout(new BorderLayout(0, 0));
	    setContentPane(contentPane);

	    JPanel panel = new JPanel();
	    panel.setBackground(new Color(52, 152, 219)); 
	    panel.setLayout(new GridLayout(2, 0, 0, 0));
	    contentPane.add(panel, BorderLayout.NORTH);

	    JLabel lblNewLabel = new JLabel("Learn Code");
	    lblNewLabel.setForeground(Color.WHITE);
	    lblNewLabel.setFont(new Font("Verdana", Font.BOLD, 28));
	    lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
	    panel.add(lblNewLabel);

	    JPanel panel_1 = new JPanel();
	    panel_1.setBackground(new Color(52, 152, 219));
	    panel.add(panel_1);
	    panel_1.setLayout(new GridLayout(1, 5, 5, 0));

	    btnJava = new JButton("Java");
	    btnJava.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnJava.setBackground(new Color(41, 128, 185));
	    btnJava.setForeground(Color.WHITE);
	    btnJava.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    panel_1.add(btnJava);

	    btnPython = new JButton("Python");
	    btnPython.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnPython.setBackground(new Color(41, 128, 185));
	    btnPython.setForeground(Color.WHITE);
	    btnPython.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    panel_1.add(btnPython);

	    panel_2 = new JPanel();
	    panel_2.setBackground(new Color(236, 240, 241)); 
	    panel_2.setLayout(new BorderLayout(0, 0));
	    contentPane.add(panel_2, BorderLayout.WEST);

	    leftMenuPanel = new JPanel();
	    leftMenuPanel.setBackground(new Color(236, 240, 241));
	    leftMenuPanel.setLayout(new GridLayout(6, 1, 0, 10)); 
	    panel_2.add(leftMenuPanel, BorderLayout.CENTER);

	    ImageIcon iconoMenu = new ImageIcon(getClass().getResource("/imagenes/iconoMenu.png"));
	    Image imgMenu = iconoMenu.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
	    botonMenu = new JButton("");
	    botonMenu.setIcon(new ImageIcon(imgMenu));
	    botonMenu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    botonMenu.setBackground(new Color(236, 240, 241));
	    botonMenu.setBorderPainted(false);
	    leftMenuPanel.add(botonMenu);

	    btnSintaxis = new JButton(bundle.getString("btnSintaxis"));
	    btnSintaxis.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnSintaxis.setBackground(new Color(52, 152, 219));
	    btnSintaxis.setForeground(Color.WHITE);
	    btnSintaxis.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    leftMenuPanel.add(btnSintaxis);

	    btnEjemplos = new JButton(bundle.getString("btnEjemplos"));
	    btnEjemplos.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnEjemplos.setBackground(new Color(52, 152, 219));
	    btnEjemplos.setForeground(Color.WHITE);
	    btnEjemplos.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    leftMenuPanel.add(btnEjemplos);

	    btnPractica = new JButton(bundle.getString("btnPractica"));
	    btnPractica.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnPractica.setBackground(new Color(52, 152, 219));
	    btnPractica.setForeground(Color.WHITE);
	    btnPractica.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    leftMenuPanel.add(btnPractica);

	    JPanel panel_3 = new JPanel();
	    panel_3.setBackground(new Color(236, 240, 241));
	    panel_3.setLayout(new BorderLayout(0, 0));
	    contentPane.add(panel_3, BorderLayout.EAST);

	    JPanel rightMenuPanel = new JPanel();
	    rightMenuPanel.setBackground(new Color(236, 240, 241));
	    rightMenuPanel.setLayout(new GridLayout(8, 1, 0, 5));
	    panel_3.add(rightMenuPanel, BorderLayout.CENTER);

	    ImageIcon iconoUsuario = new ImageIcon(getClass().getResource("/imagenes/iconoUsuario.png"));
	    Image imgUsuario = iconoUsuario.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
	    botonUsuario = new JButton("");
	    botonUsuario.setIcon(new ImageIcon(imgUsuario));
	    botonUsuario.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    botonUsuario.setBorderPainted(false);
	    rightMenuPanel.add(botonUsuario);

	    btnGenerarInforme = new JButton("Generar informe");
	    btnGenerarInforme.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnGenerarInforme.setBackground(new Color(41, 128, 185));
	    btnGenerarInforme.setForeground(Color.WHITE);
	    btnGenerarInforme.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    rightMenuPanel.add(btnGenerarInforme);

	    lblDocumentacion = new JLabel(" Documentación");
	    lblDocumentacion.setForeground(new Color(41, 128, 185));
	    lblDocumentacion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    lblDocumentacion.setFont(new Font("Verdana", Font.BOLD, 12));
	    lblDocumentacion.setHorizontalAlignment(SwingConstants.CENTER);
	    rightMenuPanel.add(lblDocumentacion);

	    txtrUsuarioActual = new JTextArea();
	    txtrUsuarioActual.setEditable(false);
	    txtrUsuarioActual.setFont(new Font("Verdana", Font.PLAIN, 14));
	    txtrUsuarioActual.setRows(2);
	    txtrUsuarioActual.setBackground(new Color(236, 240, 241));
	    rightMenuPanel.add(txtrUsuarioActual);

	    btnIngles = new JButton("Ingles");
	    btnIngles.setBackground(new Color(52, 152, 219));
	    btnIngles.setForeground(Color.WHITE);
	    btnIngles.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    rightMenuPanel.add(btnIngles);

	    btnEspañol = new JButton("Español");
	    btnEspañol.setBackground(new Color(39, 174, 96));
	    btnEspañol.setForeground(Color.WHITE);
	    btnEspañol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    rightMenuPanel.add(btnEspañol);

	    btnFrances = new JButton("Frances");
	    btnFrances.setBackground(new Color(192, 57, 43));
	    btnFrances.setForeground(Color.WHITE);
	    btnFrances.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    rightMenuPanel.add(btnFrances);

	    btnCerrarSesion = new JButton(bundle.getString("btnCerrarSesion"));
	    btnCerrarSesion.setFont(new Font("Verdana", Font.PLAIN, 12));
	    btnCerrarSesion.setBackground(new Color(231, 76, 60));
	    btnCerrarSesion.setForeground(Color.WHITE);
	    btnCerrarSesion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	    rightMenuPanel.add(btnCerrarSesion);

	    ComponentePersonalizadoIntroduccion componentePersonalizadoIntroduccion = new ComponentePersonalizadoIntroduccion(locale);
	    componentePersonalizadoIntroduccion.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 2));
	    contentPane.add(componentePersonalizadoIntroduccion, BorderLayout.CENTER);
	}
}