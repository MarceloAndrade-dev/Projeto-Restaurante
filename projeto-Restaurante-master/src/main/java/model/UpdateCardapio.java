package model;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateCardapio {

    public static void updateCardapio(Cardapio cardapio,Connection conn){
        String sql = "UPDATE cardapio SET nomeprato = ?, precoprato = ? WHERE idcardapio = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cardapio.getPrato());
            stmt.setInt(2, cardapio.getPreco());
            stmt.setInt(3, cardapio.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao fazer update do banco de dados.");
        }
    }
 }