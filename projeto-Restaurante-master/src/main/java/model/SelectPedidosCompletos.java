package model;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SelectPedidosCompletos {

    public List<Pedido> selectPedidosCompletos(Connection conn) {
        List<Pedido> pedidosCompletos = new ArrayList<>();
        String sql = "SELECT p.idpedidos, c.nomecliente, ca.nomeprato, p.datapedido " +
                "FROM pedidos p " +
                "JOIN clientes c ON p.idclientes = c.idclientes " +
                "JOIN cardapio ca ON p.idcardapio = ca.idcardapio " +
                "WHERE p.status = 1";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idPedido = rs.getInt("idpedidos");
                String nomeCliente = rs.getString("nomecliente");
                String nomeItem = rs.getString("nomeprato");
                Date dataPedido = rs.getDate("datapedido");

                Pedido pedido = new Pedido(idPedido, nomeCliente, nomeItem, dataPedido);
                pedidosCompletos.add(pedido);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao realizar selectPedidosCompletos:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        return pedidosCompletos;
    }
}
