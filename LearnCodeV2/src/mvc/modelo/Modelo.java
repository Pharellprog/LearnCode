package mvc.modelo;

import mvc.principal.UsuarioDAO;

/**
 * Clase Modelo dentro del patrón MVC.
 * 
 * Se encarga de gestionar la lógica de negocio de la aplicación,
 * mantener el usuario en sesión y coordinar las operaciones
 * relacionadas con la persistencia de datos.
 */
public class Modelo {

    private Usuario usuarioActual;
    private UsuarioDAO usuarioDAO;

    /**
     * Constructor del modelo.
     * Inicializa el DAO encargado del acceso a datos.
     */
    public Modelo() {
        usuarioDAO = new UsuarioDAO();
        // Usuarios de prueba
    }

    /**
     * Realiza el proceso de login del usuario.
     * Si el usuario no existe, se registra automáticamente.
     * 
     * @param nombre Nombre introducido por el usuario.
     * @param contraseña Contraseña introducida.
     * @return true si el acceso es correcto, false en caso contrario.
     */
    public boolean login(String nombre, String contraseña) {

        Usuario usuarioBD = usuarioDAO.loginORegistrar(nombre, contraseña);
        if (usuarioBD != null) {
            usuarioActual = usuarioBD;
            return true;
        }

        return false;
    }
    
    /**
     * Guarda el progreso del usuario actual en la base de datos.
     */
    public void guardarProgreso() {
        if (usuarioActual != null) {
        	usuarioDAO.actualizarProgreso(usuarioActual);
        }
    }

    /**
     * Obtiene el nombre del usuario actualmente en sesión.
     * 
     * @return Nombre del usuario o "Invitado" si no hay sesión activa.
     */
    public String getNombreUsuarioActual() {
        if (usuarioActual != null) {
            return usuarioActual.getNombre();
        }
        return "Invitado";
    }
    
    /**
     * Cierra la sesión actual eliminando la referencia
     * al usuario autenticado.
     */
    public void logout() {
        usuarioActual = null;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    /**
     * Indica si existe una sesión activa.
     * 
     * @return true si hay usuario autenticado, false en caso contrario.
     */
    public boolean haySesionActiva() {
        return usuarioActual != null;
    }
    
    /**
     * Indica si la sección de sintaxis está completada.
     * 
     * @return true si está completada y hay sesión activa.
     */
    public boolean isSintaxisCompletada() {
        return usuarioActual != null && usuarioActual.isSintaxisCompletada();
    }

    /**
     * Indica si las prácticas están completadas.
     * 
     * @return true si las prácticas están completadas.
     */
    public boolean isPracticasCompletadas() {
        return usuarioActual != null && usuarioActual.isPracticasCompletadas();
    }

    /**
     * Indica si los ejemplos están completados.
     * 
     * @return true si los ejemplos están completados.
     */
    public boolean isEjemplosCompletados() {
        return usuarioActual != null && usuarioActual.isEjemplosCompletados();
    }
}