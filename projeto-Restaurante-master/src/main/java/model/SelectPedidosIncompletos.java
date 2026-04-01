package model;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SelectPedidosIncompletos {

    public List<Pedido> selectPedidosIncompletos(Connection conn) {
        List<Pedido> pedidosIncompletos = new ArrayList<>();
        String sql = "SELECT p.idpedidos, " +
                "ca.nomeprato, " +
                "p.quantidade, " +
                "p.mesa " +
                "FROM pedidos p " +
                "JOIN cardapio ca ON p.idcardapio = ca.idcardapio " +
                "WHERE p.status = 0;";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idPedido = rs.getInt("idpedidos");
                String nomeItem = rs.getString("nomeprato");
                int quantidade = rs.getInt("quantidade");
                int mesa = rs.getInt("mesa");

               Pedido pedido = new Pedido(idPedido, nomeItem, quantidade, mesa);
               pedidosIncompletos.add(pedido);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao realizar selectPedidosIncompletos:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        return pedidosIncompletos;
    }
}
