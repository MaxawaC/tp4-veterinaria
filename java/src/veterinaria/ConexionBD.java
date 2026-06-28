package veterinaria;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection conectar() {

        try {

            return DriverManager.getConnection(

                    "jdbc:mysql://localhost:3307/veterinaria",

                    "root",

                    ""

            );

        } catch (Exception e) {

            System.out.println(

                    "Error de conexión: "

                    + e.getMessage()

            );

            return null;

        }

    }

}