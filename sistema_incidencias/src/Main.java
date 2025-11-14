import vista.VentanaPrincipal;
import modelo.IncidenciaDAO;
import controladores.IncidenciaController;

public class Main {
    public static void main(String[] args) {
        // Crear las instancias de vista, modelo y controlador
        VentanaPrincipal vista = new VentanaPrincipal();
        IncidenciaDAO modelo = new IncidenciaDAO();
        IncidenciaController controlador = new IncidenciaController(vista, modelo);

        // Mostrar la vista
        vista.setVisible(true);
    }
}