package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {
    private JTable tablaIncidencias;
    private JButton btnRegistrar, btnModificar, btnEliminar, btnBuscar;
    private JTextField txtBuscar;

    public VentanaPrincipal() {
        setTitle("Sistema de Registro de Incidencias Técnicas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crear la tabla
        tablaIncidencias = new JTable();
        DefaultTableModel modelo = new DefaultTableModel(new Object[]{"ID", "Tipo", "Aula", "Fecha", "Estado", "Descripci�n"}, 0);
        tablaIncidencias.setModel(modelo);

        // Crear botones y campos de b�squeda
        btnRegistrar = new JButton("Registrar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        txtBuscar = new JTextField();

        // Agregar componentes al layout
        JPanel panel = new JPanel();
        panel.add(new JScrollPane(tablaIncidencias));
        panel.add(btnRegistrar);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(txtBuscar);
        panel.add(btnBuscar);

        add(panel);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public JTable getTablaIncidencias() {
        return tablaIncidencias;
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

    public JButton getBtnModificar() {
        return btnModificar;
    }

    public JButton getBtnEliminar() {
        return btnEliminar;
    }

    public JButton getBtnBuscar() {
        return btnBuscar;
    }

    public JTextField getTxtBuscar() {
        return txtBuscar;
    }
}