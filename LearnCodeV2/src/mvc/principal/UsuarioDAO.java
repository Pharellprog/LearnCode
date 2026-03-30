package mvc.principal;

import java.sql.*;
import java.util.ArrayList;

import mvc.modelo.Usuario;

/**
 * Clase DAO encargada de gestionar el acceso a la base de datos
 * para la entidad Usuario.
 * 
 * Se encarga de:
 * - Crear la tabla si no existe.
 * - Gestionar login o registro automático.
 * - Actualizar progreso.
 * - Consultar usuarios.
 * - Limpiar la tabla.
 */
public class UsuarioDAO {

    private final String URL = "jdbc:mysql://localhost:3306/learncode";
    private final String USER = "root";
    private final String PASSWORD = "1234";

    /**
     * Constructor que verifica y crea la tabla usuarios
     * si no existe en la base de datos.
     */
    public UsuarioDAO() {

        String sqlCrearTabla = """
            CREATE TABLE IF NOT EXISTS usuarios (
                id INT AUTO_INCREMENT PRIMARY KEY,
                nombre VARCHAR(50) NOT NULL UNIQUE,
                contraseña VARCHAR(100) NOT NULL,
                contador_ejercicios INT DEFAULT 0,
                contador_ejemplos INT DEFAULT 0,
                sintaxis_completada BOOLEAN DEFAULT FALSE
            )
        """;

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            st.execute(sqlCrearTabla);
            System.out.println("Tabla usuarios verificada/creada correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Realiza el login del usuario si existe.
     * Si no existe, lo registra automáticamente.
     * 
     * @param nombre Nombre del usuario.
     * @param contraseña Contraseña introducida.
     * @return Usuario autenticado o null si la contraseña es incorrecta.
     */
    public Usuario loginORegistrar(String nombre, String contraseña) {

        String sqlBuscar = "SELECT * FROM usuarios WHERE nombre = ?";
        String sqlInsertar = """
            INSERT INTO usuarios 
            (nombre, contraseña, contador_ejercicios, contador_ejemplos, sintaxis_completada)
            VALUES (?, ?, 0, 0, false)
        """;

        Usuario usuario = null;

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            try (PreparedStatement psBuscar = con.prepareStatement(sqlBuscar)) {

                psBuscar.setString(1, nombre);
                ResultSet rs = psBuscar.executeQuery();

                if (rs.next()) {

                    String passBD = rs.getString("contraseña");

                    if (passBD.equals(contraseña)) {

                        int contEj = rs.getInt("contador_ejercicios");
                        int contEjemp = rs.getInt("contador_ejemplos");
                        boolean sintaxis = rs.getBoolean("sintaxis_completada");

                        usuario = new Usuario(nombre, contraseña, contEj, contEjemp);
                        usuario.setSintaxisCompletada(sintaxis);
                        System.out.println("Logeado");
                    }

                } else {

                    // Usuario no existe se crea automáticamente
                	System.out.println("Usuario creado.");
                    try (PreparedStatement psInsert = con.prepareStatement(sqlInsertar)) {

                        psInsert.setString(1, nombre);
                        psInsert.setString(2, contraseña);
                        psInsert.executeUpdate();

                        usuario = new Usuario(nombre, contraseña, 0, 0);
                        usuario.setSintaxisCompletada(false);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuario;
    }

    /**
     * Actualiza en la base de datos el progreso del usuario.
     * 
     * @param usuario Usuario con los datos actualizados.
     */
    public void actualizarProgreso(Usuario usuario) {

        String sql = """
            UPDATE usuarios 
            SET contador_ejercicios = ?, 
                contador_ejemplos = ?, 
                sintaxis_completada = ?
            WHERE nombre = ?
        """;

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, usuario.getContadorEjercicios());
            ps.setInt(2, usuario.getContadorEjemplos());
            ps.setBoolean(3, usuario.isSintaxisCompletada());
            ps.setString(4, usuario.getNombre());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Consulta todos los usuarios almacenados en la base de datos
     * y los muestra por consola.
     */
    public void consultarUsuarios() {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String contraseña = rs.getString("contraseña");
                int contEj = rs.getInt("contador_ejercicios");
                int contEjemp = rs.getInt("contador_ejemplos");
                boolean sintaxis = rs.getBoolean("sintaxis_completada");

                Usuario u = new Usuario(nombre, contraseña, contEj, contEjemp);
                u.setSintaxisCompletada(sintaxis);
                usuarios.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        for(Usuario u : usuarios) {
        	System.out.println(u);
        }
    }
    
    /**
     * Elimina todos los registros de la tabla usuarios.
     * Útil para pruebas o reinicio de datos.
     */
    public void limpiarTabla() {
        String sql = "DELETE FROM usuarios";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            int filasBorradas = ps.executeUpdate();
            System.out.println("Se han borrado " + filasBorradas + " usuarios de la tabla.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}