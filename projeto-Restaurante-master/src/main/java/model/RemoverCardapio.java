package model;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RemoverCardapio {

    public void removerCardapio(String nomePrato, Connection conn){
        String sql = "DELETE FROM Cardapio WHERE NOMEPRATO = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,nomePrato);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Prato removido com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Erro ao remover prato:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

    }
}
