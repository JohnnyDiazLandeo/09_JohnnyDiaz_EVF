package controladores;

import modelo.Incidencia;
import modelo.IncidenciaDAO;
import vista.VentanaPrincipal;
import javax.swing.JOptionPane;
import java.util.List;

public class IncidenciaController {
    private VentanaPrincipal vista;
    private IncidenciaDAO modelo;

    public IncidenciaController(VentanaPrincipal vista, IncidenciaDAO modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // Registrar listeners de eventos
        vista.getBtnRegistrar().addActionListener(e -> registrarIncidencia());
        vista.getBtnModificar().addActionListener(e -> modificarIncidencia());
        vista.getBtnEliminar().addActionListener(e -> eliminarIncidencia());
        vista.getBtnBuscar().addActionListener(e -> buscarIncidencias());  // Escuchador de búsqueda
    }

    public void registrarIncidencia() {
        // Validar los campos y registrar la incidencia
        Incidencia incidencia = new Incidencia(0, "PC", "Aula 101", new java.util.Date(), "Pendiente", "Pantalla rota");
        boolean exito = modelo.registrarIncidencia(incidencia);
        if (exito) {
            vista.mostrarMensaje("Incidencia registrada con éxito.");
            actualizarTabla();
        } else {
            vista.mostrarMensaje("Error al registrar la incidencia.");
        }
    }

    public void modificarIncidencia() {
        int row = vista.getTablaIncidencias().getSelectedRow();
        if (row >= 0) {
            // Obtén los datos de la incidencia seleccionada de la tabla
            int id = (int) vista.getTablaIncidencias().getValueAt(row, 0);
            String tipo = (String) vista.getTablaIncidencias().getValueAt(row, 1);
            String aula = (String) vista.getTablaIncidencias().getValueAt(row, 2);
            java.util.Date fecha = (java.util.Date) vista.getTablaIncidencias().getValueAt(row, 3);
            String estado = (String) vista.getTablaIncidencias().getValueAt(row, 4);
            String descripcion = (String) vista.getTablaIncidencias().getValueAt(row, 5);

            // Crear objeto Incidencia con los datos actualizados
            Incidencia incidenciaModificada = new Incidencia(id, tipo, aula, fecha, estado, descripcion);

            // Llamar al método del modelo para modificar la incidencia
            boolean exito = modelo.modificarIncidencia(incidenciaModificada);
            if (exito) {
                vista.mostrarMensaje("Incidencia modificada con éxito.");
                actualizarTabla();
            } else {
                vista.mostrarMensaje("Error al modificar la incidencia.");
            }
        } else {
            vista.mostrarMensaje("Seleccione una incidencia para modificar.");
        }
    }

    public void eliminarIncidencia() {
        int row = vista.getTablaIncidencias().getSelectedRow();
        if (row >= 0) {
            int id = (int) vista.getTablaIncidencias().getValueAt(row, 0);
            int respuesta = JOptionPane.showConfirmDialog(vista,
                    "¿Estás seguro de que deseas eliminar esta incidencia?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                boolean exito = modelo.eliminarIncidencia(id);
                if (exito) {
                    vista.mostrarMensaje("Incidencia eliminada con éxito.");
                    actualizarTabla();
                } else {
                    vista.mostrarMensaje("Error al eliminar la incidencia.");
                }
            }
        } else {
            vista.mostrarMensaje("Seleccione una incidencia para eliminar.");
        }
    }

    // Método para buscar incidencias
    public void buscarIncidencias() {
        String criterioBusqueda = vista.getTxtBuscar().getText().trim(); // Obtén el texto de búsqueda

        if (criterioBusqueda.isEmpty()) {
            vista.mostrarMensaje("Por favor ingresa un criterio de búsqueda.");
            return;
        }

        List<Incidencia> incidencias = modelo.buscarIncidencias(criterioBusqueda);

        if (incidencias.isEmpty()) {
            vista.mostrarMensaje("No se encontraron incidencias que coincidan con el criterio de búsqueda.");
        }

        // Actualiza la tabla con los resultados de la búsqueda
        javax.swing.table.DefaultTableModel modeloTabla = (javax.swing.table.DefaultTableModel) vista.getTablaIncidencias().getModel();
        modeloTabla.setRowCount(0); // Limpiar tabla antes de agregar filas

        for (Incidencia incidencia : incidencias) {
            modeloTabla.addRow(new Object[]{incidencia.getId(), incidencia.getTipo(), incidencia.getAula(), incidencia.getFecha(), incidencia.getEstado(), incidencia.getDescripcion()});
        }
    }

    // Método para actualizar la tabla con todas las incidencias
    public void actualizarTabla() {
        javax.swing.table.DefaultTableModel modeloTabla = (javax.swing.table.DefaultTableModel) vista.getTablaIncidencias().getModel();
        modeloTabla.setRowCount(0); // Limpiar tabla antes de agregar filas
        java.util.List<Incidencia> incidencias = modelo.obtenerIncidencias();
        for (Incidencia incidencia : incidencias) {
            modeloTabla.addRow(new Object[]{incidencia.getId(), incidencia.getTipo(), incidencia.getAula(), incidencia.getFecha(), incidencia.getEstado(), incidencia.getDescripcion()});
        }
    }
}
