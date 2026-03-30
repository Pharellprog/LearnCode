package mvc.modelo;

/**
 * Clase que representa la entidad Usuario dentro del modelo.
 * 
 * Contiene la información de autenticación y el progreso
 * del usuario dentro de la aplicación.
 */
public class Usuario {

    private String nombre;
    private String contraseña;

    private boolean sintaxisCompletada;
    private int contadorEjercicios;
    private int contadorEjemplos;

    /**
     * Constructor del usuario.
     * 
     * @param nombre Nombre del usuario.
     * @param contraseña Contraseña del usuario.
     * @param contadorEjercicios Número de ejercicios completados.
     * @param contadorEjemplos Número de ejemplos completados.
     */
    public Usuario(String nombre, String contraseña,int contadorEjercicios,int contadorEjemplos) {
		 this.nombre = nombre;
		 this.contraseña = contraseña;
		 this.contadorEjercicios = contadorEjercicios;
		 this.contadorEjemplos = contadorEjemplos;
    }
    
    public int getContadorEjercicios() {
		return contadorEjercicios;
	}
    public int getContadorEjemplos() {
		return contadorEjemplos;
	}
    
    public void setContadorEjercicios(int contadorEjercicios) {
		this.contadorEjercicios = contadorEjercicios;
	}
    public void setContadorEjemplos(int contadorEjemplos) {
		this.contadorEjemplos = contadorEjemplos;
	}

    public String getNombre() {
        return nombre;
    }

    public String getContraseña() {
        return contraseña;
    }

    // ---------- PROGRESO ----------

    public boolean isSintaxisCompletada() {
        return sintaxisCompletada;
    }

    public void setSintaxisCompletada(boolean sintaxisCompletada) {
        this.sintaxisCompletada = sintaxisCompletada;
    }

    public boolean isPracticasCompletadas() {
        return contadorEjercicios >= 6;
    }

    public boolean isEjemplosCompletados() {
        return contadorEjemplos >= 3;
    }

   @Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Usuario con nombre: " + nombre + " Con contraseña: " + contraseña;
	}
}