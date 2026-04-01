package model;

import view.adm.EditarCardapioFrame;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SelectCardapio {

    public static List<Object[]> selectCardapio(Connection conn) {
        String sql = "SELECT * FROM cardapio";
        List<Object[]> listaCardapio = new ArrayList<>();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nome = rs.getString("nomeprato");
                int preco = rs.getInt("precoprato");
                listaCardapio.add(new Object[]{nome, preco});
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao fazer select do banco. " + e.getMessage());
        }

        return listaCardapio;
    }

    public static int selectId(Connection conn, String nomeprato){
        String SQL = "SELECT idcardapio FROM CARDAPIO WHERE nomeprato = ?";

        try (PreparedStatement ps = conn.prepareStatement(SQL)){
            ps.setString(1,nomeprato);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return rs.getInt("idcardapio");
                }else {
                    throw new SQLException("Prato não encontrado: " + nomeprato);
                }
            }
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Erro ao realizar selectID:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return -1;
    }

    public static void selectCardapioModelo(Connection conn){
        String sql = "SELECT * FROM cardapio";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                EditarCardapioFrame.modelo.addRow(new Object[]{
                        rs.getInt("idcardapio"),
                        rs.getString("nomeprato"),
                        rs.getDouble("precoprato"),
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao fazer select do banco.");
        }
    }

}
