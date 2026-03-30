package mvc.principal;

import java.awt.BorderLayout;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import componentesPersonalizados.ComponentePersonalizadoEjemplos;
import componentesPersonalizados.ComponentePersonalizadoIntroduccion;
import componentesPersonalizados.ComponentePersonalizadoParaEjemplo;
import componentesPersonalizados.ComponentePersonalizadoParaEjercicio;
import componentesPersonalizados.ComponentePersonalizadoPractica;
import componentesPersonalizados.ComponentePersonalizadoSintaxis;
import mvc.Informes.Informe;
import mvc.Informes.VisualizadorInforme;
import mvc.modelo.Modelo;

public class Controlador {

	private VentanaInicioMenus ventana;
	private Modelo modelo;
	private int contadorEjercicios = 0;
	private int contadorEjemplos = 0;
	
	private String respuesta1EJ1Java = "10";
	private String respuesta2EJ1Java = "println";
	private String respuesta3EJ1Java = "n";
	private String respuesta1EJ2Java = "2";
	private String respuesta2EJ2Java = "0";
	private String respuesta3EJ2Java = "else";
	private String respuesta1EJ3Java = "4";
	private String respuesta2EJ3Java = "4";
	private String respuesta3EJ3Java = "+";

	private String respuesta1EJ1Python = "10";
	private String respuesta2EJ1Python = "n";
	private String respuesta3EJ1Python = "print";
	private String respuesta1EJ2Python = "2";
	private String respuesta2EJ2Python = "0";
	private String respuesta3EJ2Python = "else";
	private String respuesta1EJ3Python = "4";
	private String respuesta2EJ3Python = "4";
	private String respuesta3EJ3Python = "+";
	

	/** 
	 * 	Este clase Controlador es la encargada de gestionar las funcionalidades de la aplicación, como las funcionalidades al pulsar botones.
	 * 	@param	ventana	Ventana en la que se gestionan las funcionalidades.
	 * 	@param 	modelo Modelo para obtener datos.
	 */
	public Controlador(VentanaInicioMenus ventana, Modelo modelo) {
		this.ventana = ventana;
		this.modelo = modelo;
		initEventHandlers();
	}
	
	/** 
	 * Inicializa todos los ActionListener y MouseListener
	 * asociados a los componentes de la vista principal.
	 * Configura la lógica de navegación y eventos de la aplicación.
	 */
	public void initEventHandlers() {

		ventana.btnIngles.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cambiarIdioma(Locale.ENGLISH);
				ComponentePersonalizadoIntroduccion cpIntroduccion= new ComponentePersonalizadoIntroduccion(ventana.locale);
				limpiarCentro();
		        ventana.contentPane.add(cpIntroduccion, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
			}
		});

		ventana.btnEspañol.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cambiarIdioma(new Locale("es", "ES"));
				ComponentePersonalizadoIntroduccion cpIntroduccion= new ComponentePersonalizadoIntroduccion(ventana.locale);
				limpiarCentro();
		        ventana.contentPane.add(cpIntroduccion, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
				
			}
		});

		ventana.btnFrances.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cambiarIdioma(new Locale("fr", "FR"));
				ComponentePersonalizadoIntroduccion cpIntroduccion= new ComponentePersonalizadoIntroduccion(ventana.locale);
				limpiarCentro();
		        ventana.contentPane.add(cpIntroduccion, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
			}
		});

		ventana.botonUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 VentanaLogin login = new VentanaLogin(ventana.locale);
			        login.setVisible(true);
			        
			        if (login.isLoginCorrecto()) {

			            boolean acceso = modelo.login(
			                    login.getUsuario(),
			                    login.getContraseña()
			            );

			            if (acceso) {
			                JOptionPane.showMessageDialog(null, "Login correcto");

			                ventana.txtrUsuarioActual.setText(
			                    modelo.getUsuarioActual().getNombre()
			                );
			                contadorEjercicios = modelo.getUsuarioActual().getContadorEjercicios();
			                contadorEjemplos = modelo.getUsuarioActual().getContadorEjemplos();			      

			            } else {
			                JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
			            }
			        }
				
			}
		});

		ventana.btnGenerarInforme.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {

		        if (!modelo.haySesionActiva()) {
		            JOptionPane.showMessageDialog(ventana,
		                    "Debe iniciar sesión antes de generar el informe");
		            return;
		        }

		        try {
		            String usuario = modelo.getNombreUsuarioActual();
		            String idioma = ventana.locale.getDisplayLanguage();

		            boolean sintaxis = modelo.isSintaxisCompletada();
		            boolean practicas = modelo.isPracticasCompletadas();
		            boolean ejemplos = modelo.isEjemplosCompletados();

		            String check = getClass().getResource("/imagenesJasper/check.png").toString();
		            String cross = getClass().getResource("/imagenesJasper/cross.png").toString();

		            String imagenSintaxis;
		            if (sintaxis) {
		                imagenSintaxis = check;
		            } else {
		                imagenSintaxis = cross;
		            }

		            String imagenPracticas;
		            if (practicas) {
		                imagenPracticas = check;
		            } else {
		                imagenPracticas = cross;
		            }

		            String imagenEjemplos;
		            if (ejemplos) {
		                imagenEjemplos = check;
		            } else {
		                imagenEjemplos = cross;
		            }

		            Informe informe = new Informe();
		            informe.setUsuario(usuario);
		            informe.setIdioma(idioma);
		            informe.setImagenSintaxis(imagenSintaxis);
		            informe.setImagenPracticas(imagenPracticas);
		            informe.setImagenEjemplos(imagenEjemplos);

		            VisualizadorInforme.mostrarInforme(informe);

		        } catch (Exception ex) {
		            JOptionPane.showMessageDialog(ventana,
		                    "Error al generar el informe");
		            ex.printStackTrace();
		        }
		    }
		});
		ventana.lblDocumentacion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					URL url = getClass().getResource("/Documentacion/documentacion.html");
					if (url != null) {
						Desktop.getDesktop().browse(url.toURI());
					}
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});
		
		ventana.botonMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleLeftMenu();
            }
        });
		
		ventana.btnJava.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {

		        ventana.lenguaje = "java";

		        limpiarCentro();

		        ComponentePersonalizadoIntroduccion componente = new ComponentePersonalizadoIntroduccion(ventana.locale);
		        ventana.contentPane.add(componente, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
		        System.out.println("Lenguaje cambiado a Java.");
		    }
		});
		
		ventana.btnPython.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {

		        ventana.lenguaje = "python";

		        limpiarCentro();

		        ComponentePersonalizadoIntroduccion componente = new ComponentePersonalizadoIntroduccion(ventana.locale);
		        ventana.contentPane.add(componente, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
		        System.out.println("Lenguaje cambiado a Python.");
		    }
		});
		
		ventana.btnSintaxis.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				ComponentePersonalizadoSintaxis cpSintaxis = new ComponentePersonalizadoSintaxis(ventana.locale, ventana.lenguaje);
		        limpiarCentro();
		        ventana.contentPane.add(cpSintaxis, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
		        System.out.println("Sintaxis mostrado");
		        if(modelo.getUsuarioActual() != null) {
		            modelo.getUsuarioActual().setSintaxisCompletada(true);
		            modelo.guardarProgreso(); 
		        }
			}
		});
		
		ventana.btnEjemplos.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				ComponentePersonalizadoEjemplos cpEjemplos = new ComponentePersonalizadoEjemplos(ventana.locale);
				limpiarCentro();
		        ventana.contentPane.add(cpEjemplos, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();
		        System.out.println("Ejemplos mostrado");
		        cpEjemplos.getLabelEjemplo1().addMouseListener(new java.awt.event.MouseAdapter() {
		            @Override
		            public void mouseClicked(java.awt.event.MouseEvent e) {
		                System.out.println("Se hizo clic en el ejemplo 1");
		                ComponentePersonalizadoParaEjemplo cpEjemplo1 = new ComponentePersonalizadoParaEjemplo(ventana.locale, ventana.lenguaje,"calculadora");
		                limpiarCentro();
				        ventana.contentPane.add(cpEjemplo1, BorderLayout.CENTER);
				        ventana.contentPane.revalidate();
				        ventana.contentPane.repaint();
				        ejemploCompletado();
		            }
		        });
		        cpEjemplos.getLabelEjemplo2().addMouseListener(new java.awt.event.MouseAdapter() {
		            @Override
		            public void mouseClicked(java.awt.event.MouseEvent e) {
		                System.out.println("Se hizo clic en el ejemplo 2");
		                ComponentePersonalizadoParaEjemplo cpEjemplo2 = new ComponentePersonalizadoParaEjemplo(ventana.locale, ventana.lenguaje, "temporizador");
		                limpiarCentro();
				        ventana.contentPane.add(cpEjemplo2, BorderLayout.CENTER);
				        ventana.contentPane.revalidate();
				        ventana.contentPane.repaint();
				        ejemploCompletado();
		            }
		        });
		        cpEjemplos.getLabelEjemplo3().addMouseListener(new java.awt.event.MouseAdapter() {
		            @Override
		            public void mouseClicked(java.awt.event.MouseEvent e) {
		                System.out.println("Se hizo clic en el ejemplo 3");
		                ComponentePersonalizadoParaEjemplo cpEjemplo3 = new ComponentePersonalizadoParaEjemplo(ventana.locale, ventana.lenguaje,"contadorVocales");
		                limpiarCentro();
				        ventana.contentPane.add(cpEjemplo3, BorderLayout.CENTER);
				        ventana.contentPane.revalidate();
				        ventana.contentPane.repaint();
				        ejemploCompletado();
		            }
		        });
			}
		});
		
		ventana.btnPractica.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        ComponentePersonalizadoPractica cpPractica = new ComponentePersonalizadoPractica(
		                ventana.locale,
		                obtenerPorcentaje()
		        );

		        limpiarCentro();
		        ventana.contentPane.add(cpPractica, BorderLayout.CENTER);
		        ventana.contentPane.revalidate();
		        ventana.contentPane.repaint();

		        final String[] respuesta1 = {""};
		        final String[] respuesta2 = {""};
		        final String[] respuesta3 = {""};

		        cpPractica.getLblEjercicio1().addMouseListener(new MouseAdapter() {
		            @Override
		            public void mouseClicked(MouseEvent e) {
		                if (ventana.lenguaje.equals("java")) {
		                    respuesta1[0] = respuesta1EJ1Java;
		                    respuesta2[0] = respuesta2EJ1Java;
		                    respuesta3[0] = respuesta3EJ1Java;
		                } else {
		                    respuesta1[0] = respuesta1EJ1Python; // aquí podrías ajustar para otros lenguajes
		                    respuesta2[0] = respuesta2EJ1Python;
		                    respuesta3[0] = respuesta3EJ1Python;
		                }
		                abrirEjercicio("1", "variables", respuesta1[0], respuesta2[0], respuesta3[0]);
		            }
		        });

		        // Ejercicio 2
		        cpPractica.getLblEjercicio2().addMouseListener(new MouseAdapter() {
		            @Override
		            public void mouseClicked(MouseEvent e) {
		                String respuesta1 = "";
		                String respuesta2 = "";
		                String respuesta3 = "";

		                if (ventana.lenguaje.equals("java")) {
		                    respuesta1 = respuesta1EJ2Java;
		                    respuesta2 = respuesta2EJ2Java;
		                    respuesta3 = respuesta3EJ2Java;
		                } else if (ventana.lenguaje.equals("python")) {
		                    respuesta1 = respuesta1EJ2Python;
		                    respuesta2 = respuesta2EJ2Python;
		                    respuesta3 = respuesta3EJ2Python;
		                }

		                abrirEjercicio("2", "parImpar", respuesta1, respuesta2, respuesta3);
		            }
		        });

		        // Ejercicio 3
		        cpPractica.getLblEjercicio3().addMouseListener(new MouseAdapter() {
		            @Override
		            public void mouseClicked(MouseEvent e) {
		                String respuesta1 = "";
		                String respuesta2 = "";
		                String respuesta3 = "";

		                if (ventana.lenguaje.equals("java")) {
		                    respuesta1 = respuesta1EJ3Java;
		                    respuesta2 = respuesta2EJ3Java;
		                    respuesta3 = respuesta3EJ3Java;
		                } else if (ventana.lenguaje.equals("python")) {
		                    respuesta1 = respuesta1EJ3Python;
		                    respuesta2 = respuesta2EJ3Python;
		                    respuesta3 = respuesta3EJ3Python;
		                }

		                abrirEjercicio("3", "suma", respuesta1, respuesta2, respuesta3);
		            }
		        });
		    }
		});
		ventana.btnCerrarSesion.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				if (modelo.haySesionActiva()) {

			        modelo.guardarProgreso();
			        modelo.logout();

			        contadorEjercicios = 0;
			        contadorEjemplos = 0;

			        ventana.txtrUsuarioActual.setText("Invitado");

			        JOptionPane.showMessageDialog(ventana,
			                "Sesión cerrada correctamente");
			    }
			}
		});
		
    }

	/**
	 * Elimina el componente actual ubicado en la zona CENTER
	 * del BorderLayout y actualiza la vista.
	 */
	public void limpiarCentro() {
	    for (java.awt.Component c : ventana.contentPane.getComponents()) {
	        if (BorderLayout.CENTER.equals(((BorderLayout)ventana.contentPane.getLayout()).getConstraints(c))) {
	        	ventana.contentPane.remove(c);
	            break; 
	        }
	    }
	    ventana.contentPane.revalidate();
	    ventana.contentPane.repaint();   
	}
	
	/** 
	 * Cambia el idioma de la aplicación dinámicamente.
	 * Actualiza el ResourceBundle y refresca los textos visibles
	 * en los botones principales del menú.
	 * 
	 * @param newLocale Nuevo idioma seleccionado.
	 */
	private void cambiarIdioma(Locale newLocale) {
		ventana.locale = newLocale;
		
		File resDir = new File("Res");
		try {
			if (resDir.exists()) {
				URL[] urls = {resDir.toURI().toURL()};
				ClassLoader loader = new java.net.URLClassLoader(urls, 
					Thread.currentThread().getContextClassLoader());
				ventana.bundle = ResourceBundle.getBundle("idioma", ventana.locale, loader);
			} else {
				ventana.bundle = ResourceBundle.getBundle("idioma", ventana.locale);
			}
		} catch (Exception ex) {
			ventana.bundle = ResourceBundle.getBundle("idioma", ventana.locale);
		}

		ventana.btnGenerarInforme.setText(ventana.bundle.getString("btnGenerarInforme"));
		ventana.btnEjemplos.setText(ventana.bundle.getString("btnEjemplos"));
		ventana.btnSintaxis.setText(ventana.bundle.getString("btnSintaxis"));
		ventana.btnPractica.setText(ventana.bundle.getString("btnPractica"));
		ventana.btnCerrarSesion.setText(ventana.bundle.getString("btnCerrarSesion"));
	}
	
	/**
	 * Abre un ejercicio concreto en función del número y clave indicados.
	 * Carga el componente correspondiente y configura el botón de corrección.
	 *
	 * @param numero Número del ejercicio.
	 * @param clave Clave identificadora del ejercicio.
	 * @param respuesta1 Primera respuesta correcta esperada.
	 * @param respuesta2 Segunda respuesta correcta esperada.
	 * @param respuesta3 Tercera respuesta correcta esperada.
	 */
	private void abrirEjercicio(String numero, String clave, String respuesta1,String respuesta2,String respuesta3) {

	    ComponentePersonalizadoParaEjercicio cpEjercicio =
	        new ComponentePersonalizadoParaEjercicio(
	            ventana.locale,
	            ventana.lenguaje,
	            numero,
	            clave,
	            respuesta1,respuesta2,respuesta3
	        );

	    limpiarCentro();
	    ventana.contentPane.add(cpEjercicio, BorderLayout.CENTER);
	    ventana.contentPane.revalidate();
	    ventana.contentPane.repaint();

	    cpEjercicio.getBtnCorregir().addActionListener(e -> {

	        if (cpEjercicio.getCompletado()) {
	            ejercicioCompletado();

	            ventana.btnPractica.doClick();
	        }
	    });
	}
	
	/**
	 * Alterna la visibilidad y tamaño del menú lateral izquierdo.
	 * Permite expandir o contraer el menú dinámicamente.
	 */
	private void toggleLeftMenu() {
        if (ventana.menuAbierto) {
            ventana.panel_2.setPreferredSize(new Dimension(50, 50));
            ventana.btnSintaxis.setVisible(false);
            ventana.btnEjemplos.setVisible(false);
            ventana.btnPractica.setVisible(false);
        } else {
            ventana.panel_2.setPreferredSize(new Dimension(ventana.MENU_ANCHO, ventana.panel_2.getHeight()));
            ventana.btnSintaxis.setVisible(true);
            ventana.btnEjemplos.setVisible(true);
            ventana.btnPractica.setVisible(true);
            
            ventana.btnSintaxis.setPreferredSize(new Dimension(10, 2));
            ventana.btnEjemplos.setPreferredSize(new Dimension(10, 2));
            ventana.btnPractica.setPreferredSize(new Dimension(10, 2));
            
            ventana.leftMenuPanel.revalidate();
        }
        ventana.menuAbierto = !ventana.menuAbierto;
        ventana.panel_2.revalidate();
        ventana.panel_2.repaint();
        ventana.contentPane.revalidate();
        ventana.contentPane.repaint();
    }

	/**
	 * Marca un ejercicio como completado.
	 * Incrementa el contador, actualiza el usuario actual
	 * y guarda el progreso en la base de datos.
	 */
	private void ejercicioCompletado() {

	    if (contadorEjercicios < 6) {
	        contadorEjercicios++;
	    }

	    if (modelo.getUsuarioActual() != null) {

	        modelo.getUsuarioActual()
	              .setContadorEjercicios(contadorEjercicios);

	        modelo.guardarProgreso();
	    }

	    System.out.println("Ejercicio completado");
	}
	
	/**
	 * Marca un ejemplo como completado.
	 * Incrementa el contador correspondiente
	 * y guarda el progreso del usuario.
	 */
	private void ejemploCompletado() {

	    contadorEjemplos++;

	    if (modelo.getUsuarioActual() != null) {

	        modelo.getUsuarioActual()
	              .setContadorEjemplos(contadorEjemplos);

	        modelo.guardarProgreso();
	    }

	    System.out.println("Ejemplo completado");
	}
	
	/**
	 * Calcula el porcentaje de ejercicios completados.
	 *
	 * @return Porcentaje de progreso en formato String (ej: "66%").
	 */
	private String obtenerPorcentaje() {

	    int porcentaje = (contadorEjercicios * 100) / 6;
	    return porcentaje + "%";
	}
}