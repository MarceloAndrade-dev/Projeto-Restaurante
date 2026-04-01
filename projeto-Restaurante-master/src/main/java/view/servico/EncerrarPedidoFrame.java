package view.servico;

import model.SelectPedidosIncompletos;
import model.UpdateStatus;
import model.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class EncerrarPedidoFrame extends JFrame {
    private final Connection conn;

    public EncerrarPedidoFrame(Connection conn) {
        this.conn = conn;
        EncerrarPedidoFrameUI();
    }

    public void EncerrarPedidoFrameUI() {
        SelectPedidosIncompletos selectPedidosIncompletos = new SelectPedidosIncompletos();
        List<Pedido> pedidos = selectPedidosIncompletos.selectPedidosIncompletos(conn);
        System.out.println("Pedidos carregados: " + pedidos.size());

        setTitle("Encerrar Pedido");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("IDPedido");
        model.addColumn("Mesa");
        model.addColumn("Prato");
        model.addColumn("Quantidade");

        for (Pedido pedido : pedidos) {
            model.addRow(new Object[] {
                    pedido.getIdPedido(),
                    pedido.getNomeCliente(),
                    pedido.getNomeItem(),
                    pedido.getDataPedido()
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Botão de Encerrar
        JButton encerrarButton = new JButton("Encerrar Pedido");
        encerrarButton.addActionListener(e -> encerrarPedido(table));

        // Botão de Voltar
        JButton voltarButton = new JButton("Voltar");
        voltarButton.addActionListener(e -> voltar());

        // Painel para os botões
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(encerrarButton);
        buttonPanel.add(voltarButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void encerrarPedido(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            int idPedido = (int) table.getValueAt(selectedRow, 0);
            System.out.println("Encerrando pedido com ID: " + idPedido);

            // Atualiza o status do pedido no banco de dados para 1 (encerrado)
            UpdateStatus updateStatus = new UpdateStatus();
            boolean success = updateStatus.encerrarPedido(conn, idPedido);

            if (success) {
                JOptionPane.showMessageDialog(this, "Pedido encerrado com sucesso.");
                ((DefaultTableModel) table.getModel()).removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao encerrar pedido.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, selecione um pedido.");
        }
    }

    private void voltar() {
        new ServicoFrame(conn).setVisible(true);
        this.dispose();
    }
}
