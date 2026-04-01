package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class InsertPedido {

    public static void insertPedido(List<String> pedido, Connection conn, int mesa, List<Integer> quantidade) {

        String SQL = "INSERT INTO PEDIDOS (idcardapio, mesa, quantidade) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(SQL)) {

            for (int i = 0; i < pedido.size(); i++) {

                String nomeprato = pedido.get(i);
                int idcardapio = SelectCardapio.selectId(conn, nomeprato);

                int qnt = quantidade.get(i);

                ps.setInt(1, idcardapio);
                ps.setInt(2, mesa);
                ps.setInt(3,qnt);

                ps.executeUpdate();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
