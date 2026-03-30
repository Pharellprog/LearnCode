package mvc.principal;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class PantallaDeCarga extends JDialog{

   private JProgressBar barraProgreso;
   
   
   /** 
	 * 	Esta clase PantallaDeCarga es la encargada de la gestión de la pantalla de carga de la aplicación, recibe por parámetro el título de la aplicación y la ventana que debe aparecer visible al terminar la pantalla de carga.
	 * 	@param	textoFijo	Variable String que es utilizada como el título de la barra de progreso.
	 * 	@param	ventana		Ventana que debe aparecer visible al terminar la pantalla de carga.		
	 */
   public PantallaDeCarga(String textoFijo,VentanaInicioMenus ventana) {
	    
	    setBounds(100, 100, 584, 456);
	    JPanel contentPane = new JPanel();
	    contentPane.setLayout(new BorderLayout());
	    setContentPane(contentPane);
	
	    /** 
		 * Las siguientes líneas gestionan la escala de la imagen.
		 */
	    int anchoFinal = 600;
        int altoFinal = 600;
        JLabel lblImagen = new JLabel();
        ImageIcon icono = new ImageIcon(VentanaInicioMenus.class.getResource("/imagenes/iconoPantallaDeCarga.png"));

        int anchoOriginal = icono.getIconWidth();
        int altoOriginal = icono.getIconHeight();

        double relacionAncho = (double)anchoFinal / anchoOriginal;
        double relacionAlto = (double)altoFinal / altoOriginal;

        double relacion = Math.min(relacionAlto, relacionAncho);

        int anchoRecomendado = (int)(anchoOriginal * relacion);
        int altoRecomendado = (int)(altoOriginal * relacion);
        Image imagenEscalada = icono.getImage().getScaledInstance(anchoRecomendado, altoRecomendado, Image.SCALE_SMOOTH);
        lblImagen.setIcon(new ImageIcon(imagenEscalada));
        contentPane.add(lblImagen, BorderLayout.CENTER);
	
	    JPanel panelInferior = new JPanel();
	    panelInferior.setLayout(new GridLayout(2, 1, 0, 0));
	    barraProgreso = new JProgressBar();
	    barraProgreso.setStringPainted(true);
	    panelInferior.add(barraProgreso);
	
	    JLabel lblTextoFijo = new JLabel(textoFijo);
	    lblTextoFijo.setForeground(Color.BLUE);
	    lblTextoFijo.setHorizontalAlignment(SwingConstants.CENTER);
	    panelInferior.add(lblTextoFijo);
	
	    contentPane.add(panelInferior, BorderLayout.SOUTH);
	
	    setResizable(false);
	    setUndecorated(true);
	    setLocationRelativeTo(null);
	    setVisible(true);
	    new Thread(new Runnable() {
	        @Override
	        public void run() {
	            try {
	                iniciarBarraCarga();
	            } catch (InterruptedException e) {
	                throw new RuntimeException(e);
	            }
	            dispose();
	            ventana.setVisible(true);
	            ventana.setLocationRelativeTo(null);
	        }
	    }).start();
	   
	}

   /** 
	 * 	Este método inicializa la barra de carga y llama al método actualizarBarraProgreso(i) el cual actualiza el valor de la barra de carga en cada iteración. 
	 */
   private void iniciarBarraCarga() throws InterruptedException {
      for(int i = 0; i <= 100; i++){
         Thread.sleep(40);
         actualizarBarraProgreso(i);
      }
   }

   private void actualizarBarraProgreso(int valor) {
      SwingUtilities.invokeLater(new Runnable() {
         @Override
         public void run() {
            barraProgreso.setValue(valor);
         }
      });
   }
}