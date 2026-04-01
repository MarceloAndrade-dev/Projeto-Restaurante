package view.servico;

import view.HomeFrame;

import java.sql.Connection;

public class ServicoFrame extends javax.swing.JFrame {

    private final Connection conn;

    public ServicoFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        btnPedido = new javax.swing.JButton();
        btnEncerrar = new javax.swing.JButton();
        btnCardapio = new javax.swing.JButton();
        btnRetornar = new javax.swing.JButton(); // Novo botão
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        btnPedido.setText("Criar Pedido");
        btnPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPedidoActionPerformed(evt);
            }
        });
        getContentPane().add(btnPedido);
        btnPedido.setBounds(30, 40, 130, 23);

        btnEncerrar.setText("Encerrar Pedido");
        btnEncerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEncerrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEncerrar);
        btnEncerrar.setBounds(200, 40, 130, 23);

        btnCardapio.setText("Cardapio");
        btnCardapio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCardapioActionPerformed(evt);
            }
        });
        getContentPane().add(btnCardapio);
        btnCardapio.setBounds(115, 100, 130, 23);

        btnRetornar.setText("<-"); // Botão de retorno
        btnRetornar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetornarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRetornar);
        btnRetornar.setBounds(10, 470, 60, 30);

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\cuisineEnsopado.png")); // NOI18N
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, 0, 360, 540);

        setSize(375, 550);
        setLocationRelativeTo(null);
    }

    private void btnPedidoActionPerformed(java.awt.event.ActionEvent evt) {
        CriarPedidoFrame criarPedidoFrame = new CriarPedidoFrame(conn);
        criarPedidoFrame.setVisible(true);
        criarPedidoFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnEncerrarActionPerformed(java.awt.event.ActionEvent evt) {
        EncerrarPedidoFrame encerrarPedidoFrame = new EncerrarPedidoFrame(conn);
        encerrarPedidoFrame.setVisible(true);
        encerrarPedidoFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnCardapioActionPerformed(java.awt.event.ActionEvent evt) {
        CardapioFrame cardapioFrame = new CardapioFrame(conn);
        cardapioFrame.setVisible(true);
        cardapioFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnRetornarActionPerformed(java.awt.event.ActionEvent evt) {
        HomeFrame homeFrame = new HomeFrame();
        homeFrame.setVisible(true);
        homeFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private javax.swing.JButton btnCardapio;
    private javax.swing.JButton btnEncerrar;
    private javax.swing.JButton btnPedido;
    private javax.swing.JButton btnRetornar; // Nova declaração
    private javax.swing.JLabel lblBackground;
}
