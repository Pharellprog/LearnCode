package mvc.principal;

import mvc.modelo.Modelo;

/** 
 * 	Esta clase es la que se debe ejecutar para iniciar la aplicación.
 */
public class Principal_LC {

	/** 
	 * El main inicializa todas las clases necesarias para el correcto funcionamiento de la aplicación.
	 */
	public static void main(String[] args) {
		VentanaInicioMenus ventanaInicioMenus = new VentanaInicioMenus();
		PantallaDeCarga pantallaDeCarga = new PantallaDeCarga("Cargando",ventanaInicioMenus);
		pantallaDeCarga.setVisible(true);
		Modelo modelo = new Modelo();
		Controlador controlador = new Controlador(ventanaInicioMenus, modelo);
	}

	
}