package mvc.Informes;

/**
 *	La clase Informe es donde se almacenan los datos del informe.
 */
public class Informe {

    private String usuario;
    private String idioma;

    private String imagenSintaxis;
    private String imagenPracticas;
    private String imagenEjemplos;
    
    public String getUsuario() {
        return usuario;
    }

    public String getIdioma() {
        return idioma;
    }

    public String getImagenSintaxis() {
        return imagenSintaxis;
    }

    public String getImagenPracticas() {
        return imagenPracticas;
    }

    public String getImagenEjemplos() {
        return imagenEjemplos;
    }   

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public void setImagenSintaxis(String imagenSintaxis) {
        this.imagenSintaxis = imagenSintaxis;
    }

    public void setImagenPracticas(String imagenPracticas) {
        this.imagenPracticas = imagenPracticas;
    }

    public void setImagenEjemplos(String imagenEjemplos) {
        this.imagenEjemplos = imagenEjemplos;
    }
}
