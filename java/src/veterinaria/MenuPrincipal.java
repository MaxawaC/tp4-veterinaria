package veterinaria;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {

        setTitle("Sistema Veterinario");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel(
                "SISTEMA VETERINARIO",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                24
        ));

        JButton btnTurnos =
                new JButton("Gestionar Turnos");

        JButton btnHistorial =
                new JButton("Historial Clínico");

        JButton btnInventario =
                new JButton("Inventario");

        JButton btnReportes =
                new JButton("Reportes");

        JButton btnSalir =
                new JButton("Salir");

        btnTurnos.addActionListener(e -> {
            new GestionTurnos().setVisible(true);
        });

        btnHistorial.addActionListener(e -> {
            new GestionHistorial().setVisible(true);
        });

        btnInventario.addActionListener(e -> {
            new GestionInventario().setVisible(true);
        });

        btnReportes.addActionListener(e -> {
            new GestionReportes().setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            System.exit(0);
        });

        panel.add(titulo);
        panel.add(btnTurnos);
        panel.add(btnHistorial);
        panel.add(btnInventario);
        panel.add(btnReportes);
        panel.add(btnSalir);

        add(panel);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new MenuPrincipal().setVisible(true);

        });
    }
}
