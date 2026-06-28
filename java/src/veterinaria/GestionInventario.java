package veterinaria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class GestionInventario extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private Connection conexion;

public GestionInventario() {

    conectar();

    setTitle("Inventario");
    setSize(1000,600);
    setLocationRelativeTo(null);

    Color fondo =
            new Color(245,248,250);

    JPanel panelPrincipal =
            new JPanel(
                    new BorderLayout(10,10)
            );

    panelPrincipal.setBackground(fondo);

    JLabel titulo =
            new JLabel(
                    "GESTIÓN DE INVENTARIO",
                    SwingConstants.CENTER
            );

    titulo.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    26
            )
    );

    panelPrincipal.add(
            titulo,
            BorderLayout.NORTH
    );

    modelo = new DefaultTableModel();

    modelo.addColumn("ID");
    modelo.addColumn("Producto");
    modelo.addColumn("Categoria");
    modelo.addColumn("Cantidad");
    modelo.addColumn("Precio");
    modelo.addColumn("Vencimiento");

    tabla = new JTable(modelo);

    tabla.setRowHeight(28);

    JScrollPane scroll =
            new JScrollPane(tabla);

    panelPrincipal.add(
            scroll,
            BorderLayout.CENTER
    );

    JPanel panelBotones =
            new JPanel();

    JButton btnAgregar =
            new JButton("Agregar");

    JButton btnModificar =
            new JButton("Modificar");

    JButton btnEliminar =
            new JButton("Eliminar");

    JButton btnActualizar =
            new JButton("Actualizar");

    JButton btnVolver =
            new JButton("Volver al Menú");
    
    JButton[] botones = {
    btnAgregar,
    btnModificar,
    btnEliminar,
    btnActualizar,
    btnVolver
};

for (JButton boton : botones) {

    boton.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    14
            )
    );

    boton.setBackground(
            new Color(
                    52,
                    152,
                    219
            )
    );

    boton.setForeground(
            Color.WHITE
    );

    boton.setFocusPainted(false);

    boton.setPreferredSize(
            new Dimension(
                    180,
                    40
            )
    );
}

    panelBotones.add(btnAgregar);
    panelBotones.add(btnModificar);
    panelBotones.add(btnEliminar);
    panelBotones.add(btnActualizar);
    panelBotones.add(btnVolver);

    btnVolver.addActionListener(e -> {

        new MenuPrincipal()
                .setVisible(true);

        dispose();

    });

    panelPrincipal.add(
            panelBotones,
            BorderLayout.SOUTH
    );

    add(panelPrincipal);

    cargarDatos();
}

    private void conectar() {

        try {

            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/veterinaria",
                    "root",
                    ""
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void cargarDatos() {

        try {

            modelo.setRowCount(0);

            String sql =
                    "SELECT * FROM inventario";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{

                    rs.getInt("id_producto"),
                    rs.getString("nombre_producto"),
                    rs.getString("categoria"),
                    rs.getInt("cantidad"),
                    rs.getDouble("precio"),
                    rs.getString("fecha_vencimiento")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}