package view.adm;

import model.SelectCardapio;
import model.UpdateCardapio;
import model.Cardapio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;

public class EditarCardapioFrame extends JFrame {
    private JTable tabela;
    public static DefaultTableModel modelo;
    private final Connection conn;

    public EditarCardapioFrame(Connection conn) {
        this.conn = conn;

        setTitle("Editar Cardápio");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(new String[]{"ID", "Nome", "Preço"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 0;
            }
        };

        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        add(scroll, BorderLayout.CENTER);

        // Painel de botões
        JPanel painelBotoes = new JPanel();
        JButton btnVoltar = new JButton("Voltar");

        btnVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                voltar();
            }
        });

        painelBotoes.add(btnVoltar);
        add(painelBotoes, BorderLayout.SOUTH);

        // Carregar dados
        SelectCardapio.selectCardapioModelo(conn);

        // Atualização automática no banco ao editar
        modelo.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (e.getType() == TableModelEvent.UPDATE) {
                    int linha = e.getFirstRow();
                    atualizarBanco(linha);
                }
            }
        });

        setVisible(true);
    }

    private void atualizarBanco(int linha) {
        int id = (int) modelo.getValueAt(linha, 0);
        String prato = (String) modelo.getValueAt(linha, 1);

        Object precoObj = modelo.getValueAt(linha, 2);
        int preco = 0;

        if (precoObj instanceof Number) {
            preco = ((Number) precoObj).intValue();
        } else {
            try {
                preco = (int) Double.parseDouble(precoObj.toString().replace(",", "."));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Preço inválido: " + precoObj);
                return;
            }
        }

        Cardapio cardapio = new Cardapio(id, preco, prato);
        UpdateCardapio.updateCardapio(cardapio, conn);
    }

    private void voltar() {
        new AdmFrame(conn).setVisible(true);
        this.dispose();
    }
}
