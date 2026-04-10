package vallegrande.sistemastareas.View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TareaCrudView extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtTarea, txtEstado;

    // Datos compartidos con el sistema procedural
    private static ArrayList<String> tareas = new ArrayList<>();
    private static ArrayList<String> estados = new ArrayList<>();

    public TareaCrudView() {
        // Inicializar datos de ejemplo
        if (tareas.isEmpty()) {
            tareas.add("Estudiar Java");
            estados.add("Pendiente");
            tareas.add("Hacer compras");
            estados.add("En progreso");
        }

        setTitle("Sistema de Tareas");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(52, 73, 94));
        JLabel titulo = new JLabel("Gestion de Tareas");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(titulo);
        add(header, BorderLayout.NORTH);

        // FORMULARIO
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Datos de la Tarea"));
        form.setBackground(Color.WHITE);

        txtTarea = new JTextField();
        txtEstado = new JTextField();

        form.add(new JLabel("Tarea:"));
        form.add(txtTarea);
        form.add(new JLabel("Estado:"));
        form.add(txtEstado);

        add(form, BorderLayout.BEFORE_FIRST_LINE);

        // TABLA
        modelo = new DefaultTableModel(new String[]{"Tarea", "Estado"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // BOTONES
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botones.setBackground(Color.WHITE);

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        btnAgregar.setBackground(new Color(39, 174, 96));
        btnAgregar.setForeground(Color.WHITE);

        btnEditar.setBackground(new Color(41, 128, 185));
        btnEditar.setForeground(Color.WHITE);

        btnEliminar.setBackground(new Color(192, 57, 43));
        btnEliminar.setForeground(Color.WHITE);

        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnEliminar);

        add(botones, BorderLayout.SOUTH);

        // EVENTOS
        btnAgregar.addActionListener(e -> {
            if (validar()) {
                agregarTarea(txtTarea.getText(), txtEstado.getText());
                limpiar();
                cargarTabla();
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                eliminarTarea(fila);
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione una tarea");
            }
        });

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                String tareaActual = tareas.get(fila);
                String estadoActual = estados.get(fila);

                String nuevaTarea = JOptionPane.showInputDialog("Tarea:", tareaActual);
                String nuevoEstado = JOptionPane.showInputDialog("Estado:", estadoActual);

                if (nuevaTarea != null && nuevoEstado != null &&
                        !nuevaTarea.isEmpty() && !nuevoEstado.isEmpty()) {
                    editarTarea(fila, nuevaTarea, nuevoEstado);
                    cargarTabla();
                } else if (nuevaTarea != null || nuevoEstado != null) {
                    JOptionPane.showMessageDialog(this, "Campos vacios no permitidos");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione una tarea");
            }
        });

        cargarTabla();
    }

    private boolean validar() {
        if (txtTarea.getText().isEmpty() || txtEstado.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return false;
        }
        return true;
    }

    private void limpiar() {
        txtTarea.setText("");
        txtEstado.setText("");
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (int i = 0; i < tareas.size(); i++) {
            modelo.addRow(new Object[]{
                    tareas.get(i),
                    estados.get(i)
            });
        }
    }

    // Métodos CRUD
    private void agregarTarea(String tarea, String estado) {
        tareas.add(tarea);
        estados.add(estado);
        JOptionPane.showMessageDialog(this, "Tarea agregada exitosamente!");
    }

    private void eliminarTarea(int indice) {
        String tareaEliminada = tareas.remove(indice);
        estados.remove(indice);
        JOptionPane.showMessageDialog(this, "Tarea eliminada: " + tareaEliminada);
    }

    private void editarTarea(int indice, String nuevaTarea, String nuevoEstado) {
        tareas.set(indice, nuevaTarea);
        estados.set(indice, nuevoEstado);
        JOptionPane.showMessageDialog(this, "Tarea actualizada exitosamente!");
    }

    // Métodos estáticos para compartir datos con el sistema procedural
    public static ArrayList<String> getTareas() {
        return tareas;
    }

    public static ArrayList<String> getEstados() {
        return estados;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TareaCrudView().setVisible(true);
        });
    }
}
