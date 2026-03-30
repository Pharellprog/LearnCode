package mvc.documentacion;

import java.awt.Desktop;
import java.net.URI;

public class DocumentacionWeb {

    public static void abrir(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}