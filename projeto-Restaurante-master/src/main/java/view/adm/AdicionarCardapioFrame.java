package view.adm;

import model.InsertCardapio;
import model.Cardapio;

import java.sql.Connection;

/**
 *
 * @author Marce
 */
public class AdicionarCardapioFrame extends javax.swing.JFrame {

    private final Connection conn;

    public AdicionarCardapioFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtPrato = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        btnCadastro = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        lblBackground = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        // Labels
        jLabel1.setFont(new java.awt.Font("Palatino Linotype", 0, 18));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Prato:");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(80, 60, 60, 30);

        jLabel2.setFont(new java.awt.Font("Palatino Linotype", 0, 18));
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Preço:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(80, 100, 60, 30);

        // Campos de texto
        getContentPane().add(txtPrato);
        txtPrato.setBounds(150, 65, 130, 22);

        getContentPane().add(txtPreco);
        txtPreco.setBounds(150, 105, 130, 22);

        // Botão de cadastro
        btnCadastro.setText("Enviar");
        btnCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastroActionPerformed(evt);
            }
        });
        getContentPane().add(btnCadastro);
        btnCadastro.setBounds(150, 150, 80, 23);

        // Botão de voltar
        btnVoltar.setText("<-");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        getContentPane().add(btnVoltar);
        btnVoltar.setBounds(10, 230, 60, 23);

        // Imagem de fundo
        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\AdmBackground.png"));
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, 0, 380, 260);

        setSize(396, 298);
        setLocationRelativeTo(null);
    }

    private void btnCadastroActionPerformed(java.awt.event.ActionEvent evt) {
        String prato = txtPrato.getText();
        int preco;

        try {
            preco = Integer.parseInt(txtPreco.getText());
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Preço inválido. Digite um número.");
            return;
        }

        Cardapio cardapio = new Cardapio(prato, preco);
        InsertCardapio insertCardapio = new InsertCardapio();
        insertCardapio.insertCardarpio(cardapio, this.conn);
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose(); // Fecha a janela atual
        new AdmFrame(conn).setVisible(true); // Abre a tela do admin
    }

    private javax.swing.JButton btnCadastro;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txtPrato;
    private javax.swing.JTextField txtPreco;
    private javax.swing.JLabel lblBackground;
}
