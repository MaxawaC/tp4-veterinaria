package veterinaria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GestionTurnos extends JFrame {

    private JTextField txtMascota;
    private JTextField txtPropietario;
    private JTextField txtFecha;
    private JTextField txtHora;
    private JComboBox<String> cbVeterinario;
    private JTextField txtMotivo;
    private JComboBox<String> cbEstado;
    private JTable tabla;
    private DefaultTableModel modelo;

    Connection conexion;

    public GestionTurnos() {
        conectarBaseDatos();
        inicializarComponentes();
        cargarTurnos();
    }

    private void conectarBaseDatos() {
        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/veterinaria",
                    "root",
                    ""
            );
            System.out.println("Conexión exitosa");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al conectar con MySQL:\n" + e.getMessage()
            );
        }
    }

    private void inicializarComponentes() {
        setTitle("Sistema Veterinario - Gestión de Turnos");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Color fondo = new Color(245, 248, 250);
        Color colorBoton = new Color(52, 152, 219);
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(fondo);
        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel("Sistema de Gestión Veterinaria");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(fondo);
        panelSuperior.add(titulo, BorderLayout.CENTER);
        JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 12, 12));
        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Registro de Turnos")
        );

        Font fuente = new Font("Segoe UI", Font.PLAIN, 15);
        JLabel lblMascota = new JLabel("Mascota:");
        lblMascota.setFont(fuente);
        txtMascota = new JTextField();
        txtMascota.setFont(fuente);
       
        JLabel lblPropietario = new JLabel("Propietario:");
        lblPropietario.setFont(fuente);
        txtPropietario = new JTextField();
        txtPropietario.setFont(fuente);
        
        JLabel lblFecha = new JLabel("Fecha:");
        lblFecha.setFont(fuente);
        txtFecha = new JTextField();
        txtFecha.setFont(fuente);
        
        JLabel lblHora = new JLabel("Hora:");
        lblHora.setFont(fuente);
        txtHora = new JTextField();
        txtHora.setFont(fuente);

        JLabel lblVeterinario = new JLabel("Veterinario:");
        lblVeterinario.setFont(fuente);
        cbVeterinario = new JComboBox<>();
        cbVeterinario.addItem("Dr. Fernando Pérez");
        cbVeterinario.setFont(fuente);

        JLabel lblMotivo = new JLabel("Motivo:");
        lblMotivo.setFont(fuente);
        txtMotivo = new JTextField();
        txtMotivo.setFont(fuente);

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(fuente);
        cbEstado = new JComboBox<>();
        cbEstado.addItem("Programado");
        cbEstado.addItem("Confirmado");
        cbEstado.addItem("Finalizado");
        cbEstado.addItem("Cancelado");

        panelFormulario.add(lblMascota);
        panelFormulario.add(txtMascota);

        panelFormulario.add(lblPropietario);
        panelFormulario.add(txtPropietario);

        panelFormulario.add(lblFecha);
        panelFormulario.add(txtFecha);

        panelFormulario.add(lblHora);
        panelFormulario.add(txtHora);

        panelFormulario.add(lblVeterinario);
        panelFormulario.add(cbVeterinario);

        panelFormulario.add(lblMotivo);
        panelFormulario.add(txtMotivo);

        panelFormulario.add(lblEstado);
        panelFormulario.add(cbEstado);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10)
        );
        panelBotones.setBackground(fondo);
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        //JButton btnSalir = new JButton("Salir");
        JButton btnMenu = new JButton("Menú Principal");
        JButton[] botones = {
                btnRegistrar,
                btnEditar,
                btnEliminar,
                btnLimpiar,
                btnMenu,
        //        btnSalir
        };

        for (JButton boton : botones) {
            boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            boton.setBackground(colorBoton);
            boton.setForeground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.setPreferredSize(new Dimension(140, 40));
            panelBotones.add(boton);
        }

        String columnas[] = {
                "ID",
                "Mascota",
                "Propietario",
                "Fecha",
                "Hora",
                "Veterinario",
                "Motivo",
                "Estado"
        };

        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabla.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        JScrollPane scroll = new JScrollPane(tabla);
        btnRegistrar.addActionListener(e -> registrarTurno());
        btnEditar.addActionListener(e -> editarTurno());
        btnEliminar.addActionListener(e -> eliminarTurno());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnMenu.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            dispose();
        });
        //btnSalir.addActionListener(e -> dispose());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                txtMascota.setText(
                        modelo.getValueAt(fila, 1).toString()
                );
                txtPropietario.setText(
                        modelo.getValueAt(fila, 2).toString()
                );
                txtFecha.setText(
                        modelo.getValueAt(fila, 3).toString()
                );
                txtHora.setText(
                        modelo.getValueAt(fila, 4).toString()
                );
                cbVeterinario.setSelectedItem(
                        modelo.getValueAt(fila, 5).toString()
                );
                txtMotivo.setText(
                        modelo.getValueAt(fila, 6).toString()
                );
                cbEstado.setSelectedItem(
                        modelo.getValueAt(fila, 7).toString()
                );
            }
        });

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.WEST);
        panelPrincipal.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
    }

    private void registrarTurno() {
        try {
            if(txtMascota.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(
                    this,
                        "Debe ingresar el nombre de la mascota."
                );
                txtMascota.requestFocus();
                return;
}
            Mascota mascota = new Mascota(
                    txtMascota.getText(),
                    "",
                    "",
                    4
            );
            
            if(txtPropietario.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(
                    this,
                        "Debe ingresar el propietario."
                );
                txtPropietario.requestFocus();
                return;
}
            if(txtMotivo.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(
                    this,
                        "Debe ingresar el motivo."
                );
                txtMotivo.requestFocus();            
                return;
}
            if(!txtFecha.getText().matches("\\d{2}/\\d{2}/\\d{4}")){
                JOptionPane.showMessageDialog(
                    this,
                        "La fecha debe tener formato DD/MM/AAAA."
                );
                txtFecha.requestFocus();
                return;
}
            if(!txtHora.getText().matches("\\d{2}:\\d{2}")){
                JOptionPane.showMessageDialog(
                    this,
                        "La hora debe tener formato HH:MM."
                );
                txtHora.requestFocus();
                return;
}
            
            Turno turno = new Turno(
                    mascota,
                    txtFecha.getText(),
                    txtHora.getText(),
                    txtMotivo.getText(),
                    cbEstado.getSelectedItem().toString()
            );
            String sql =
                    "INSERT INTO turnos_java " +
                    "(mascota, propietario, fecha, hora, veterinario, motivo, estado) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(
                    1,
                    turno.getMascota().getNombre()
            );
            ps.setString(2, txtPropietario.getText());
            ps.setString(
                    3,
                    turno.getFecha()
            );
            ps.setString(4, txtHora.getText());
            ps.setString(5,cbVeterinario.getSelectedItem().toString());
            ps.setString(6, txtMotivo.getText());
            ps.setString(7, cbEstado.getSelectedItem().toString());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(
                    this,
                    "Turno registrado correctamente."
            );
            limpiarCampos();
            cargarTurnos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al registrar:\n" + e.getMessage()
            );
        }
    }

    private void editarTurno() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un turno."
            );
            return;
        }

        try {
            int id = Integer.parseInt(
                    modelo.getValueAt(fila, 0).toString()
            );
            String sql =
                    "UPDATE turnos_java SET " +
                    "mascota=?, propietario=?, fecha=?, hora=?, veterinario=?, motivo=?, estado=? " +
                    "WHERE id_turno=?";

            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, txtMascota.getText());
            ps.setString(2, txtPropietario.getText());
            ps.setString(3, txtFecha.getText());
            ps.setString(4, txtHora.getText());
            ps.setString(5, cbVeterinario.getSelectedItem().toString());
            ps.setString(6, txtMotivo.getText());
            ps.setString(7, cbEstado.getSelectedItem().toString());
            ps.setInt(8, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(
                    this,
                    "Turno editado correctamente."
            );

            limpiarCampos();
            cargarTurnos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al editar:\n" + e.getMessage()
            );
        }
    }

    private void cargarTurnos() {
        try {
            modelo.setRowCount(0);
            String sql = "SELECT * FROM turnos_java";
            PreparedStatement ps =
                    conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{
                        rs.getInt("id_turno"),
                        rs.getString("mascota"),
                        rs.getString("propietario"),
                        rs.getString("fecha"),
                        rs.getString("hora"),
                        rs.getString("veterinario"),
                        rs.getString("motivo"),
                        rs.getString("estado")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar datos:\n" + e.getMessage()
            );
        }
    }
    
    private void eliminarTurno() {
        int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(
                    this,
                        "Seleccione un turno."
                );
                    return;
            }
        int confirmar = JOptionPane.showConfirmDialog(
            this,
                "¿Desea eliminar el turno seleccionado?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );
            if (confirmar != JOptionPane.YES_OPTION)
            return;

    try {
        int id = Integer.parseInt(
                modelo.getValueAt(fila,0).toString()
        );
        String sql =
                "DELETE FROM turnos_java WHERE id_turno=?";
        PreparedStatement ps =
                conexion.prepareStatement(sql);
        ps.setInt(1,id);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(
                this,
                "Turno eliminado correctamente."
        );
        cargarTurnos();
        limpiarCampos();
    }
    
    catch(Exception e){
        JOptionPane.showMessageDialog(
                this,
                e.getMessage()
        );
    }
}

    private void limpiarCampos() {
        txtMascota.setText("");
        txtPropietario.setText("");
        txtFecha.setText("");
        txtHora.setText("");
        cbVeterinario.setSelectedIndex(0);
        txtMotivo.setText("");
        cbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestionTurnos ventana =
                    new GestionTurnos();
            ventana.setVisible(true);
        });
    }
}