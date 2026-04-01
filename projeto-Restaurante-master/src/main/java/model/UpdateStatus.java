package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStatus {

    public boolean encerrarPedido(Connection conn, int idPedido) {
        String sql = "UPDATE pedidos SET status = 1 WHERE idpedidos = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPedido);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;  // Se a atualização for bem-sucedida
        } catch (SQLException e) {
            e.printStackTrace();
            return false;  // Caso ocorra um erro
        }
    }
}
