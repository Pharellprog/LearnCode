package componentesPersonalizados;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Locale;
import java.util.ResourceBundle;

public class ComponentePersonalizadoParaEjercicio extends JPanel {

    private static final long serialVersionUID = 1L;
    private ResourceBundle bundle;

    private JLabel lblEjercicio;
    private JTextArea txtEnunciado;
    private JTextArea txtCodigo;

    private JLabel lblRespuesta1;
    private JTextField respuesta1;

    private JLabel lblRespuesta2;
    private JTextField respuesta2;

    private JLabel lblRespuesta3;
    private JTextField respuesta3;

    private JButton btnLimpiar;
    private JButton btnCorregir;

    private boolean completado = false;

    public ComponentePersonalizadoParaEjercicio(
            Locale locale,
            String lenguaje,
            String numeroEjercicio,
            String nombreEjercicio,
            String resp1,
            String resp2,
            String resp3) {

        bundle = ResourceBundle.getBundle("etiquetas", locale);

        String baseKey = "ejercicio" + numeroEjercicio + "." + lenguaje + "." + nombreEjercicio;

        setLayout(new BorderLayout());

        // Título
        lblEjercicio = new JLabel(bundle.getString(baseKey + ".titulo"));
        lblEjercicio.setHorizontalAlignment(SwingConstants.CENTER);
        lblEjercicio.setFont(new Font("Times New Roman", Font.BOLD, 24));
        add(lblEjercicio, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(3,1));
        add(panel, BorderLayout.CENTER);

        // Enunciado
        txtEnunciado = new JTextArea(
                bundle.getString(baseKey + ".objetivos").replace("\\n","\n"));
        txtEnunciado.setEditable(false);
        panel.add(txtEnunciado);

        // Código
        txtCodigo = new JTextArea(
                bundle.getString(baseKey + ".codigo").replace("\\n","\n"));
        txtCodigo.setEditable(false);
        panel.add(txtCodigo);

        // Panel respuestas
        JPanel panelRespuestas = new JPanel(new GridLayout(3,1));
        panel.add(panelRespuestas);

        // Respuesta 1
        lblRespuesta1 = new JLabel(bundle.getString(baseKey + ".respuesta1"));
        respuesta1 = new JTextField();
        panelRespuestas.add(crearPanelRespuesta(lblRespuesta1, respuesta1));

        // Respuesta 2
        lblRespuesta2 = new JLabel(bundle.getString(baseKey + ".respuesta2"));
        respuesta2 = new JTextField();
        panelRespuestas.add(crearPanelRespuesta(lblRespuesta2, respuesta2));

        // Respuesta 3
        lblRespuesta3 = new JLabel(bundle.getString(baseKey + ".respuesta3"));
        respuesta3 = new JTextField();
        panelRespuestas.add(crearPanelRespuesta(lblRespuesta3, respuesta3));

        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(1,2));
        add(panelBotones, BorderLayout.SOUTH);

        btnLimpiar = new JButton(bundle.getString("ejercicio.boton.limpiar"));
        btnCorregir = new JButton(bundle.getString("ejercicio.boton.corregir"));

        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCorregir);

        btnLimpiar.addActionListener(e -> {
            respuesta1.setText("");
            respuesta2.setText("");
            respuesta3.setText("");
        });

        btnCorregir.addActionListener((ActionEvent e) -> {

            boolean esCorrecto = true;

            if(!respuesta1.getText().equals(resp1)){
                lblRespuesta1.setForeground(Color.RED);
                esCorrecto = false;
            }

            if(!respuesta2.getText().equals(resp2)){
                lblRespuesta2.setForeground(Color.RED);
                esCorrecto = false;
            }

            if(!respuesta3.getText().equals(resp3)){
                lblRespuesta3.setForeground(Color.RED);
                esCorrecto = false;
            }

            if(esCorrecto){
                lblRespuesta1.setForeground(Color.GREEN);
                lblRespuesta2.setForeground(Color.GREEN);
                lblRespuesta3.setForeground(Color.GREEN);
                JOptionPane.showMessageDialog(null,"Correcto");
                completado = true;
            } else {
                JOptionPane.showMessageDialog(null,"Incorrecto");
            }
        });
    }

    private JPanel crearPanelRespuesta(JLabel label, JTextField field){
        JPanel p = new JPanel();
        p.add(label);
        p.add(field);
        field.setColumns(10);
        return p;
    }

    public boolean isCompletado(){
        return completado;
    }
    
    public JButton getBtnCorregir() {
    	return btnCorregir;
    }
    public boolean getCompletado() {
    	return completado; 
    }
}