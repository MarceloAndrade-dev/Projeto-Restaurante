package view.clientes;

import view.HomeFrame;
import view.servico.EncerrarPedidoFrame;

import java.sql.Connection;

/**
 *
 * @author Marce
 */
public class ClientesFrame extends javax.swing.JFrame {

    private final Connection conn;

    public ClientesFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    private void initComponents() {

        btnCadastro = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        btnCadastro.setText("Cadastrar");
        btnCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastroActionPerformed(evt);
            }
        });
        getContentPane().add(btnCadastro);
        btnCadastro.setBounds(330, 150, 90, 90);

        btnVoltar.setText("<-");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        getContentPane().add(btnVoltar);
        btnVoltar.setBounds(10, 10, 60, 30);

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\clientesBackground.png")); // NOI18N
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, 0, 750, 400);

        setSize(755, 438);
        setLocationRelativeTo(null);
    }

    private void btnCadastroActionPerformed(java.awt.event.ActionEvent evt) {
        CadastrarClienteFrame cadastrar = new CadastrarClienteFrame(conn);
        cadastrar.setVisible(true);
        cadastrar.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        HomeFrame home = new HomeFrame();
        home.setVisible(true);
        home.setLocationRelativeTo(null);
        this.dispose();
    }

    private javax.swing.JButton btnCadastro;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblBackground;
}
