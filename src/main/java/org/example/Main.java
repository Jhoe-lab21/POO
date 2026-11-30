package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    // 1. Atributos (Página 12)
    private EstudianteControlador controlador;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtCodigo, txtNombres, txtApellidos;

    public Main() {
        controlador = new EstudianteControlador();
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.interfazEstudiante();
    }

    public void interfazEstudiante() {
        // 2. Crear ventana (Sin extends)
        JFrame frame = new JFrame("App Estudiantes");
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // 3. Panel Formulario (Norte)
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2));
        panelFormulario.setBackground(Color.GRAY);

        panelFormulario.add(new JLabel("Codigo:"));
        txtCodigo = new JTextField();
        panelFormulario.add(txtCodigo);

        panelFormulario.add(new JLabel("Nombres:"));
        txtNombres = new JTextField();
        panelFormulario.add(txtNombres);

        panelFormulario.add(new JLabel("Apellidos:"));
        txtApellidos = new JTextField();
        panelFormulario.add(txtApellidos);

        frame.add(panelFormulario, BorderLayout.NORTH);

        // 4. Panel Botones (Sur)
        JPanel panelBotones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);

        frame.add(panelBotones, BorderLayout.SOUTH);

        // 5. Tabla (Centro)
        tableModel = new DefaultTableModel(new String[]{"CODIGO", "NOMBRES", "APELLIDOS"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        // 6. Eventos (ActionListeners)
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarEstudiante();
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarEstudiante();
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarEstudiante();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarEstudiante();
            }
        });

        // 7. Configuración final (Las 3 líneas de tu imagen)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // --- MÉTODOS DE LÓGICA DE LA VISTA ---

    public void agregarEstudiante() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            String nombres = txtNombres.getText();
            String apellidos = txtApellidos.getText();

            Estudiante nuevo = new Estudiante(codigo, nombres, apellidos);
            controlador.agregarEstudiante(nuevo); // Llama al controlador

            listarEstudiante(); // Refresca la tabla
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "El código debe ser un número");
        }
    }

    public void listarEstudiante() {
        // Limpia la tabla visual
        tableModel.setRowCount(0);
        // Recorre la lista del controlador y la dibuja en la tabla
        for (Estudiante est : controlador.listarEstudiante()) {
            tableModel.addRow(new Object[]{est.getCodigo(), est.getNombres(), est.getApellidos()});
        }
    }

    public void buscarEstudiante() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            Estudiante est = controlador.buscarEstudiante(codigo);
            if (est != null) {
                txtNombres.setText(est.getNombres());
                txtApellidos.setText(est.getApellidos());
            } else {
                JOptionPane.showMessageDialog(null, "No encontrado");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ingrese un código válido");
        }
    }

    public void editarEstudiante() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            String nombres = txtNombres.getText();
            String apellidos = txtApellidos.getText();

            Estudiante editado = new Estudiante(codigo, nombres, apellidos);
            controlador.editarEstudiante(codigo, editado); // Llama al controlador

            listarEstudiante(); // Refresca la tabla
            limpiarCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al editar");
        }
    }

    public void eliminarEstudiante() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            controlador.eliminarEstudiante(codigo); // Llama al controlador

            listarEstudiante(); // Refresca la tabla
            limpiarCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar");
        }
    }

    public void limpiarCampos() {
        txtCodigo.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
    }
}