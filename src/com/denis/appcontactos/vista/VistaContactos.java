package com.denis.appcontactos.vista;

/**
 *
 * @author denis
 */


import com.denis.appcontactos.dao.ContactoDAO;
import com.denis.appcontactos.modelo.Contacto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VistaContactos extends JPanel {

    private JTextField txtNombre, txtDireccion, txtCorreo, txtTelefono, txtCelular;
    private JTextField txtBuscar;
    private JTable tablaContactos;
    private DefaultTableModel modeloTabla;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnMostrar, btnBuscar;
    private ContactoDAO contactoDAO;
    private int idSeleccionado = -1;

    public VistaContactos() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));

        contactoDAO = new ContactoDAO();

        // === PANEL FORMULARIO ===
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Gestión de Contactos"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fuente = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblDireccion = new JLabel("Dirección:");
        JLabel lblCorreo = new JLabel("Correo:");
        JLabel lblTelefono = new JLabel("Teléfono:");
        JLabel lblCelular = new JLabel("Celular:");

        txtNombre = new JTextField(20);
        txtDireccion = new JTextField(20);
        txtCorreo = new JTextField(20);
        txtTelefono = new JTextField(20);
        txtCelular = new JTextField(20);

        lblNombre.setFont(fuente);
        lblDireccion.setFont(fuente);
        lblCorreo.setFont(fuente);
        lblTelefono.setFont(fuente);
        lblCelular.setFont(fuente);

        txtNombre.setFont(fuente);
        txtDireccion.setFont(fuente);
        txtCorreo.setFont(fuente);
        txtTelefono.setFont(fuente);
        txtCelular.setFont(fuente);

        gbc.gridx = 0; gbc.gridy = 0; panelFormulario.add(lblNombre, gbc);
        gbc.gridx = 1; panelFormulario.add(txtNombre, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelFormulario.add(lblDireccion, gbc);
        gbc.gridx = 1; panelFormulario.add(txtDireccion, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panelFormulario.add(lblCorreo, gbc);
        gbc.gridx = 1; panelFormulario.add(txtCorreo, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panelFormulario.add(lblTelefono, gbc);
        gbc.gridx = 1; panelFormulario.add(txtTelefono, gbc);
        gbc.gridx = 0; gbc.gridy = 4; panelFormulario.add(lblCelular, gbc);
        gbc.gridx = 1; panelFormulario.add(txtCelular, gbc);

        // === PANEL BOTONES ===
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(new Color(240, 242, 245));
        panelBotones.setPreferredSize(new Dimension(0, 70));

        btnAgregar = crearBoton("Agregar", new Color(46, 204, 113));
        btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        btnEliminar = crearBoton("Eliminar", new Color(231, 76, 60));
        btnLimpiar = crearBoton("Limpiar", new Color(241, 196, 15));
        btnMostrar = crearBoton("Mostrar", new Color(155, 89, 182));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnMostrar);

        // === PANEL BUSCAR ===
        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        panelBuscar.setBackground(new Color(245, 247, 250));

        txtBuscar = new JTextField(20);
        txtBuscar.setFont(fuente);
        btnBuscar = crearBoton("Buscar", new Color(52, 152, 219));

        panelBuscar.add(txtBuscar);
        panelBuscar.add(btnBuscar);

        // === PANEL NORTE CONTENEDOR ===
        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.add(panelFormulario, BorderLayout.NORTH);
        panelNorte.add(panelBuscar, BorderLayout.SOUTH);
        add(panelNorte, BorderLayout.NORTH);

        // === TABLA ===
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Dirección", "Correo", "Teléfono", "Celular"}, 0);
        tablaContactos = new JTable(modeloTabla);
        tablaContactos.setFont(fuente);
        tablaContactos.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(tablaContactos);
        add(scroll, BorderLayout.CENTER);

        add(panelBotones, BorderLayout.SOUTH);

        // === EVENTOS ===
        btnAgregar.addActionListener(e -> agregarContacto());
        btnActualizar.addActionListener(e -> actualizarContacto());
        btnEliminar.addActionListener(e -> eliminarContacto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnMostrar.addActionListener(e -> cargarContactos());
        btnBuscar.addActionListener(e -> buscarContacto());

        tablaContactos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaContactos.getSelectedRow();
                if (fila >= 0) {
                    idSeleccionado = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtDireccion.setText(modeloTabla.getValueAt(fila, 2).toString());
                    txtCorreo.setText(modeloTabla.getValueAt(fila, 3).toString());
                    txtTelefono.setText(modeloTabla.getValueAt(fila, 4).toString());
                    txtCelular.setText(modeloTabla.getValueAt(fila, 5).toString());
                }
            }
        });

        cargarContactos();
    }

    private JButton crearBoton(String texto, Color colorBase) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(colorBase);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(colorBase.darker());
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(colorBase);
            }
        });
        return btn;
    }

    // ================= MÉTODODOS CRUD =================

    private void agregarContacto() {
        if (txtNombre.getText().isEmpty() || txtDireccion.getText().isEmpty() || 
            txtCorreo.getText().isEmpty() || txtTelefono.getText().isEmpty() || 
            txtCelular.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return;
        }

        int telefono, celular;
        try {
            telefono = Integer.parseInt(txtTelefono.getText());
            celular = Integer.parseInt(txtCelular.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Teléfono y Celular deben ser números");
            return;
        }

        Contacto c = new Contacto();
        c.setNombre(txtNombre.getText());
        c.setDireccion(txtDireccion.getText());
        c.setCorreo(txtCorreo.getText());
        c.setTelefono(telefono);
        c.setCelular(celular);

        contactoDAO.insertarContacto(c);
        JOptionPane.showMessageDialog(this, "Contacto agregado correctamente");

        limpiarCampos();
        cargarContactos();
    }

    private void actualizarContacto() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un contacto de la tabla");
            return;
        }

        if (txtNombre.getText().isEmpty() || txtDireccion.getText().isEmpty() ||
            txtCorreo.getText().isEmpty() || txtTelefono.getText().isEmpty() ||
            txtCelular.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return;
        }

        int telefono, celular;
        try {
            telefono = Integer.parseInt(txtTelefono.getText());
            celular = Integer.parseInt(txtCelular.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Teléfono y Celular deben ser números");
            return;
        }

        Contacto c = new Contacto();
        c.setIdContacto(idSeleccionado);
        c.setNombre(txtNombre.getText());
        c.setDireccion(txtDireccion.getText());
        c.setCorreo(txtCorreo.getText());
        c.setTelefono(telefono);
        c.setCelular(celular);

        contactoDAO.actualizarContacto(c);
        JOptionPane.showMessageDialog(this, "Contacto actualizado correctamente");

        limpiarCampos();
        cargarContactos();
    }

    private void eliminarContacto() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un contacto de la tabla");
            return;
        }
        contactoDAO.eliminarContacto(idSeleccionado);
        JOptionPane.showMessageDialog(this, "Contacto eliminado correctamente");
        limpiarCampos();
        cargarContactos();
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtDireccion.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtCelular.setText("");
        txtBuscar.setText("");
        idSeleccionado = -1;
    }

    private void cargarContactos() {
        modeloTabla.setRowCount(0);
        List<Contacto> lista = contactoDAO.listarContactos();
        for (Contacto c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getIdContacto(),
                c.getNombre(),
                c.getDireccion(),
                c.getCorreo(),
                c.getTelefono(),
                c.getCelular()
            });
        }
    }

    private void buscarContacto() {
        String criterio = txtBuscar.getText().trim();
        if (criterio.isEmpty()) {
            cargarContactos(); // Si no hay texto, muestra todos
            return;
        }
        modeloTabla.setRowCount(0);
        List<Contacto> lista = contactoDAO.buscarContactos(criterio);
        for (Contacto c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getIdContacto(),
                c.getNombre(),
                c.getDireccion(),
                c.getCorreo(),
                c.getTelefono(),
                c.getCelular()
            });
        }
    }
}