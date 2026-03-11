import Estructura.Agencia;
import Interfaz.VentanaPrincipal;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            Agencia agencia = new Agencia();
            VentanaPrincipal ventana = new VentanaPrincipal(agencia);
            ventana.setVisible(true);
        });
    }
}