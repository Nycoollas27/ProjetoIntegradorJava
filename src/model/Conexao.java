package model;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection conectar() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/escola",
                    "root",
                    ""
            );

            System.out.println("Conectado com sucesso!");

        } catch (Exception e) {

            System.out.println("Erro ao conectar: " + e.getMessage());

        }

        return conn;
    }

}