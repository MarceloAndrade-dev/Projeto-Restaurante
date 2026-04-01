package model;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertCardapio {

    public void insertCardarpio(Cardapio cardapio, Connection conn){
        String sql = "INSERT INTO Cardapio (nomeprato,precoprato) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)){

            String prato = cardapio.getPrato();
            int preco = cardapio.getPreco();

            ps.setString(1,prato);
            ps.setInt(2,preco);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Prato cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar prato:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

    }
}
