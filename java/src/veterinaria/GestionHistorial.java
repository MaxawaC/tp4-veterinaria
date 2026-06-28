package veterinaria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class GestionHistorial extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private Connection conexion;

public GestionHistorial() {

    conectar();

    setTitle("Historial Clínico");
    setSize(1000, 600);
    setLocationRelativeTo(null);

    Color fondo = new Color(245,248,250);

    JPanel panelPrincipal =
            new JPanel(new BorderLayout(10,10));

    panelPrincipal.setBackground(fondo);

    JLabel titulo =
            new JLabel(
                    "HISTORIAL CLÍNICO",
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
    modelo.addColumn("Fecha");
    modelo.addColumn("Diagnóstico");
    modelo.addColumn("Tratamiento");
    modelo.addColumn("Observaciones");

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

    JButton btnVolver =
            new JButton("Volver al Menú");
    
    JButton[] botones = {
    btnAgregar,
    btnModificar,
    btnEliminar,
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

btnVolver.setBackground(
        new Color(
                52,
                152,
                219
        )
);

btnVolver.setForeground(
        Color.WHITE
);

btnVolver.setFocusPainted(false);

btnVolver.setPreferredSize(
        new Dimension(
                180,
                40
        )
);

    panelBotones.add(btnAgregar);
    panelBotones.add(btnModificar);
    panelBotones.add(btnEliminar);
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
                    "SELECT * FROM historial_clinico";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                modelo.addRow(new Object[]{

                    rs.getInt("id_historial"),
                    rs.getString("fecha_consulta"),
                    rs.getString("diagnostico"),
                    rs.getString("tratamiento"),
                    rs.getString("observaciones")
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