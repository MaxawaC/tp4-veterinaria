package veterinaria;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class GestionReportes extends JFrame {

    private Connection conexion;

    public GestionReportes() {

        conectar();

        setTitle("Reportes");
        setSize(900, 650);
        setLocationRelativeTo(null);
        
        JPanel panelPrincipal =
        new JPanel(
                new BorderLayout(
                        10,
                        10
                )
        );

JPanel panelTarjetas =
        new JPanel(
                new GridLayout(
                        3,
                        2,
                        20,
                        20
                )
        );

panelTarjetas.setBorder(
        BorderFactory.createEmptyBorder(
                20,
                20,
                20,
                20
        )
);

        panelTarjetas.add(
                crearTarjeta(
                        "Mascotas",
                        String.valueOf(
                                contar("mascota")
                        )
                )
        );

        panelTarjetas.add(
                crearTarjeta(
                        "Propietarios",
                        String.valueOf(
                                contar("propietario")
                        )
                )
        );

        panelTarjetas.add(
                crearTarjeta(
                        "Veterinarios",
                        String.valueOf(
                                contar("veterinario")
                        )
                )
        );

        panelTarjetas.add(
                crearTarjeta(
                        "Inventario",
                        String.valueOf(
                                contar("inventario")
                        )
                )
        );

        panelTarjetas.add(
                crearTarjeta(
                        "Historiales",
                        String.valueOf(
                                contar("historial_clinico")
                        )
                )
        );

        panelTarjetas.add(
                crearTarjeta(
                        "Turnos",
                        String.valueOf(
                                contar("turnos_java")
                        )
                )
        );
        
        JButton btnVolver =
        new JButton(
                "Volver al Menú"
        );

        btnVolver.setFont(
        new Font(
                "Segoe UI",
                Font.BOLD,
                14
        )
);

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

btnVolver.addActionListener(e -> {

    new MenuPrincipal().setVisible(true);

    dispose();

});

JPanel panelInferior =
        new JPanel();

panelInferior.add(
        btnVolver
);

panelPrincipal.add(
        panelTarjetas,
        BorderLayout.CENTER
);

panelPrincipal.add(
        panelInferior,
        BorderLayout.SOUTH
);

add(panelPrincipal);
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

    private int contar(String tabla) {

        try {

            String sql =
                    "SELECT COUNT(*) FROM " + tabla;

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            rs.next();

            return rs.getInt(1);

        } catch (Exception e) {

            return 0;
        }
    }

private JPanel crearTarjeta(
        String titulo,
        String valor
) {

    JPanel panel = new JPanel(
            new BorderLayout()
    );

    panel.setPreferredSize(
            new Dimension(
                    250,
                    150
            )
    );

    panel.setBackground(
            Color.WHITE
    );

    panel.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(
                                    52,
                                    152,
                                    219
                            ),
                            2
                    ),
                    BorderFactory.createEmptyBorder(
                            15,
                            15,
                            15,
                            15
                    )
            )
    );

    JLabel lblTitulo =
            new JLabel(
                    titulo,
                    SwingConstants.CENTER
            );

    lblTitulo.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    18
            )
    );

    JLabel lblValor =
            new JLabel(
                    valor,
                    SwingConstants.CENTER
            );

    lblValor.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    42
            )
    );

    panel.add(
            lblTitulo,
            BorderLayout.NORTH
    );

    panel.add(
            lblValor,
            BorderLayout.CENTER
    );

    return panel;
}
}