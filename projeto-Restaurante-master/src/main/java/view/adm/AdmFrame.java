package view.adm;

import view.HomeFrame;
import java.sql.Connection;

/**
 *
 * @author Marce
 */
public class AdmFrame extends javax.swing.JFrame {

    private final Connection conn;

    public AdmFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    private void initComponents() {

        lblCardapio = new javax.swing.JLabel();
        btnAdicionar = new javax.swing.JButton();
        btnRemover = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        btnPedidos = new javax.swing.JButton();
        lblBackground = new javax.swing.JLabel();
        btnRetornar = new javax.swing.JButton(); // botão de retorno

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        lblCardapio.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblCardapio.setForeground(new java.awt.Color(255, 255, 255));
        lblCardapio.setText("Cardapio");
        getContentPane().add(lblCardapio);
        lblCardapio.setBounds(80, 20, 80, 26);

        btnAdicionar.setText("Adicionar Item");
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdicionar);
        btnAdicionar.setBounds(60, 80, 110, 23);

        btnRemover.setText("Remover Item");
        btnRemover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverActionPerformed(evt);
            }
        });
        getContentPane().add(btnRemover);
        btnRemover.setBounds(60, 120, 110, 23);

        btnEditar.setText("Editar Item");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEditar);
        btnEditar.setBounds(60, 160, 110, 23);

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        getContentPane().add(jSeparator1);
        jSeparator1.setBounds(240, 0, 10, 360);

        btnPedidos.setText("Banco Pedidos");
        btnPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPedidosActionPerformed(evt);
            }
        });
        getContentPane().add(btnPedidos);
        btnPedidos.setBounds(280, 20, 133, 170);

        btnRetornar.setText("<-");
        btnRetornar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetornarActionPerformed(evt);
            }
        });
        getContentPane().add(btnRetornar);
        btnRetornar.setBounds(10, 10, 50, 25); // posição e tamanho do botão de retorno

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\AdmBackground.png")); // NOI18N
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, 0, 480, 360);

        setSize(485, 255); // ou o tamanho que você quiser, um pouco maior que a imagem de fundo
        setLocationRelativeTo(null); // centraliza na tela
    }

    private void btnPedidosActionPerformed(java.awt.event.ActionEvent evt) {
        PedidosCompletosFrame pedidosCompletosFrame = new PedidosCompletosFrame(conn);
        pedidosCompletosFrame.setVisible(true);
        pedidosCompletosFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {
        AdicionarCardapioFrame adicionar = new AdicionarCardapioFrame(conn);
        adicionar.setVisible(true);
        adicionar.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {
        RemoverCardapioFrame remover = new RemoverCardapioFrame(conn);
        remover.setVisible(true);
        remover.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {
        EditarCardapioFrame editar = new EditarCardapioFrame(conn);
        editar.setVisible(true);
        editar.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnRetornarActionPerformed(java.awt.event.ActionEvent evt) {
        HomeFrame homeFrame = new HomeFrame();
        homeFrame.setVisible(true);
        homeFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    // Declarações dos componentes
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnPedidos;
    private javax.swing.JButton btnRemover;
    private javax.swing.JButton btnRetornar;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblCardapio;
}
