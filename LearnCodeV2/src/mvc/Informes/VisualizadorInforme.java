package mvc.Informes;

import java.util.ArrayList;
import java.util.List;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *	La clase VisualizadorInforme es la encargada de generar el informe.
 */
public class VisualizadorInforme {

	/**
	 *	Este método estático es el encargado de generar y mostrar el informe.
	 *	@param	informe		Recibe el parámetro informe el cual contiene los datos necesarios para el informe.
	 */
	public static void mostrarInforme(Informe informe) {

		try {			

			JasperReport jasperReport = (JasperReport) JRLoader
					.loadObject(VisualizadorInforme.class.getResource("/informes/informe.jasper"));

			List<Informe> lista = new ArrayList<>();
			lista.add(informe);

			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(lista);

			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, dataSource);

			JasperViewer.viewReport(jasperPrint, false);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
