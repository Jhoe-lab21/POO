package dev.fcav;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    // 1. Componentes globales
    private ProductoControlador controlador;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtId, txtNombre, txtPrecio, txtStock;

    public Main() {
        controlador = new ProductoControlador();
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.interfazProductos();
    }

    // 2. Método de la interfaz
    public void interfazProductos() {
        JFrame frame = new JFrame("App Productos");
        frame.setSize(600, 450);
        frame.setLayout(new BorderLayout());

        // --- PANEL FORMULARIO (NORTE) ---
        JPanel panelForm = new JPanel(new GridLayout(4, 2));
        panelForm.setBackground(Color.LIGHT_GRAY);

        panelForm.add(new JLabel("ID (para buscar/editar/eliminar):"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        panelForm.add(txtPrecio);

        panelForm.add(new JLabel("Stock:"));
        txtStock = new JTextField();
        panelForm.add(txtStock);

        frame.add(panelForm, BorderLayout.NORTH);

        // --- PANEL BOTONES (SUR) ---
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

        // --- TABLA (CENTRO) ---
        tableModel = new DefaultTableModel(new String[]{"ID", "NOMBRE", "PRECIO", "STOCK"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS ---
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { agregarProducto(); }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { buscarProducto(); }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { editarProducto(); }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { eliminarProducto(); }
        });

        // --- CONFIGURACIÓN FINAL (Las 3 líneas de tu imagen) ---
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Cargar los datos de MySQL al abrir la ventana
        listarProductos();
    }

    // --- MÉTODOS DE LÓGICA (Conectan UI con Controlador) ---

    public void agregarProducto() {
        try {
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Producto p = new Producto();
            p.setNombre(nombre);
            p.setPrecio(precio);
            p.setStock(stock);

            controlador.agregarProducto(p);
            listarProductos(); // Refresca la tabla
            limpiarCampos();
            JOptionPane.showMessageDialog(null, "Producto agregado a MySQL");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: Revisa los datos numéricos");
        }
    }

    public void listarProductos() {
        tableModel.setRowCount(0); // Limpia la tabla visual
        for (Producto p : controlador.listarProductos()) {
            tableModel.addRow(new Object[]{p.getId(), p.getNombre(), p.getPrecio(), p.getStock()});
        }
    }

    public void buscarProducto() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Producto p = controlador.buscarProducto(id);

            if (p != null) {
                txtNombre.setText(p.getNombre());
                txtPrecio.setText(String.valueOf(p.getPrecio()));
                txtStock.setText(String.valueOf(p.getStock()));
            } else {
                JOptionPane.showMessageDialog(null, "Producto no encontrado");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ingrese un ID válido");
        }
    }

    public void editarProducto() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Producto p = new Producto(id, nombre, precio, stock);
            controlador.editarProducto(p);

            listarProductos();
            limpiarCampos();
            JOptionPane.showMessageDialog(null, "Producto actualizado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al editar");
        }
    }

    public void eliminarProducto() {
        try {
            int id = Integer.parseInt(txtId.getText());
            controlador.eliminarProducto(id);

            listarProductos();
            limpiarCampos();
            JOptionPane.showMessageDialog(null, "Producto eliminado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Ingrese un ID válido");
        }
    }

    public void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
    }
}