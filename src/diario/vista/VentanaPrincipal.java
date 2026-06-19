package diario.vista;

import diario.Diario;
import diario.Viaje;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal(Diario diario) {

        setTitle("Diario de Viajes");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior (formulario)
        JPanel panelFormulario = new JPanel();

        JLabel lblDestino = new JLabel("Destino:");
        JTextField txtDestino = new JTextField(10);

        JLabel lblFecha = new JLabel("Fecha:");
        JTextField txtFecha = new JTextField(10);

        JLabel lblKm = new JLabel("Km:");
        JTextField txtKm = new JTextField(5);

        JLabel lblNotas = new JLabel("Notas:");
        JTextField txtNotas = new JTextField(20);

        JButton btnAgregar = new JButton("Añadir viaje");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnMostrarTodos = new JButton("Mostrar Todos");
        JButton btnEliminarViaje = new JButton("Eliminar Viaje");

        panelFormulario.add(lblDestino);
        panelFormulario.add(txtDestino);

        panelFormulario.add(lblFecha);
        panelFormulario.add(txtFecha);

        panelFormulario.add(lblKm);
        panelFormulario.add(txtKm);

        panelFormulario.add(lblNotas);
        panelFormulario.add(txtNotas);

        panelFormulario.add(btnAgregar);
        panelFormulario.add(btnBuscar);
        panelFormulario.add(btnMostrarTodos);
        panelFormulario.add(btnEliminarViaje);

        add(panelFormulario, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {"Destino", "Fecha", "Km", "Notas"};

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        JTable tablaViajes = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tablaViajes);

        add(scroll, BorderLayout.CENTER);

        // Cargar viajes existentes en la tabla
        for (Viaje v : diario.getListaViajes()) {
            modelo.addRow(new Object[]{
                v.getDestino(),
                v.getFecha(),
                v.getKm(),
                v.getNotas()
            });
        }

        // Acción del botón Añadir viaje
        btnAgregar.addActionListener(e -> {

            String destino = txtDestino.getText();
            String fecha = txtFecha.getText();
            String kmTexto = txtKm.getText();
            String notas = txtNotas.getText();

            int km;

            try {
                km = Integer.parseInt(kmTexto);
            } catch (NumberFormatException ex) {
               JOptionPane.showMessageDialog(
                this,
                "Los kilómetros deben ser un número."
               );
               return;
            }

            Viaje nuevoViaje = new Viaje(destino, fecha, km, notas);

            diario.agregarViaje(nuevoViaje);
            diario.guardarArchivo("diario.txt");

            modelo.addRow(new Object[]{
                nuevoViaje.getDestino(),
                nuevoViaje.getFecha(),
                nuevoViaje.getKm(),
                nuevoViaje.getNotas()
            });

            // Limpiar campos
            txtDestino.setText("");
            txtFecha.setText("");
            txtKm.setText("");
            txtNotas.setText("");
        });

        btnBuscar.addActionListener(e -> {
            String destinoBuscado = txtDestino.getText();

            modelo.setRowCount(0);

            for (Viaje v : diario.getListaViajes()) {
                if (v.getDestino().equalsIgnoreCase(destinoBuscado)) {
                    modelo.addRow(new Object[]{
                        v.getDestino(),
                        v.getFecha(),
                        v.getKm(),
                        v.getNotas()
                    });
                }
            }
        });

        btnMostrarTodos.addActionListener(e -> {

            modelo.setRowCount(0);

            for (Viaje v : diario.getListaViajes()) {
                modelo.addRow(new Object[]{
                    v.getDestino(),
                    v.getFecha(),
                    v.getKm(),
                    v.getNotas()
                });
            }
        });

        btnEliminarViaje.addActionListener(e -> {

            int filaSeleccionada = tablaViajes.getSelectedRow();

            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(
                       this,
                        "Selecciona un viaje para eliminar."
                );
            }

            diario.getListaViajes().remove(filaSeleccionada);
            modelo.removeRow(filaSeleccionada);
            diario.guardarArchivo("diario.txt");

        });
    }
}
