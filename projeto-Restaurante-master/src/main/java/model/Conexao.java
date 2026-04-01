package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static final String url = "jdbc:mysql://localhost:3306/rest_cuisine";
    public static final String usuario = "root";
    public static final String senha = "root";

    private static Connection conn;

    public static Connection getConn(){
        try{
            if (conn == null || conn.isClosed()){
                conn = DriverManager.getConnection(url,usuario,senha);
            }
            return conn;
        } catch (SQLException e) {
            System.out.println("ERRO NA CONEXAO: " + e.getMessage());
            return null;
        }
    }

    public static void closeConexao() {
        if (conn != null) {
            try {
                conn.close();
                conn = null;
            } catch (SQLException e) {
                System.out.println("Erro ao fechar a conexão: " + e.getMessage());
            }
        }
    }

}
