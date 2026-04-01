package view.adm;

import model.SelectPedidosCompletos;
import model.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.util.List;

public class PedidosCompletosFrame extends JFrame {

    private final Connection conn;

    public PedidosCompletosFrame(Connection conn) {
        this.conn = conn;
        SelectPedidosCompletos selectPedidosCompletos = new SelectPedidosCompletos();
        List<Pedido> pedidos = selectPedidosCompletos.selectPedidosCompletos(conn);
        System.out.println("Pedidos carregados: " + pedidos.size());

        setTitle("Pedidos Completos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("IDPedido");
        model.addColumn("Cliente");
        model.addColumn("Prato");
        model.addColumn("Data do Pedido");

        for (Pedido pedido : pedidos) {
            model.addRow(new Object[]{
                    pedido.getIdPedido(),
                    pedido.getNomeCliente(),
                    pedido.getNomeItem(),
                    pedido.getDataPedido()
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Painel com botão Voltar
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

        setVisible(true);
    }

    private void voltar() {
        new AdmFrame(conn).setVisible(true);
        this.dispose();
    }
}
