package model;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertCliente {

    public void insertCliente(Cliente cliente, Connection conn){
        String Sql = "INSERT INTO Clientes (nomecliente, cpfcliente, telefonecliente) VALUES (?, ?, ?)";


        try (PreparedStatement ps = conn.prepareStatement(Sql)){

            String nomeCliente = cliente.getNomeCliente();
            String cpfCliente = cliente.getCpfCliente();
            String telefoneCliente = cliente.getTelefoneCliente();

            ps.setString(1,nomeCliente);
            ps.setString(2,cpfCliente);
            ps.setString(3,telefoneCliente);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Conta cadastrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente:\n" + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

    }

}
