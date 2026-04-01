package view.adm;

import java.sql.Connection;

public class RemoverCardapioFrame extends javax.swing.JFrame {

    private final Connection conn;

    public RemoverCardapioFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    private void initComponents() {

        lblPrato = new javax.swing.JLabel();
        txtPrato = new javax.swing.JTextField();
        btnRemover = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(false);
        getContentPane().setLayout(null);

        // Label "Prato"
        lblPrato.setFont(new java.awt.Font("Palatino Linotype", 0, 18));
        lblPrato.setForeground(new java.awt.Color(255, 255, 255));
        lblPrato.setText("Prato:");
        getContentPane().add(lblPrato);
        lblPrato.setBounds(30, 40, 60, 30); // Alinhado verticalmente ao centro do campo

        // Campo de texto
        txtPrato.setBounds(100, 42, 160, 30); // Alinhado com o label
        getContentPane().add(txtPrato);

        // Botão Remover
        btnRemover.setText("Remover");
        btnRemover.setBounds(100, 85, 160, 30); // Mesma largura do campo
        btnRemover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverActionPerformed(evt);
            }
        });
        getContentPane().add(btnRemover);

        // Botão Voltar
        btnVoltar.setText("<-");
        btnVoltar.setBounds(10, 130, 60, 25);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        getContentPane().add(btnVoltar);

        // Imagem de fundo
        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\AdmBackground.png"));
        lblBackground.setBounds(0, 0, 300, 180);
        getContentPane().add(lblBackground);

        // Tamanho da janela
        setSize(300, 200);
        setLocationRelativeTo(null);
    }

    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {
        // Lógica de remoção pode ser implementada aqui
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
        new AdmFrame(conn).setVisible(true);
    }

    // Declarações
    private javax.swing.JButton btnRemover;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblPrato;
    private javax.swing.JTextField txtPrato;
    private javax.swing.JLabel lblBackground;
}
