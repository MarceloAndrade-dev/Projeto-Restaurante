package view.clientes;

import model.InsertCliente;
import model.Cliente;

import java.sql.Connection;

/**
 *
 * @author Marce
 */
public class CadastrarClienteFrame extends javax.swing.JFrame {

    private final Connection conn;

    public CadastrarClienteFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    private void initComponents() {

        jPasswordField1 = new javax.swing.JPasswordField();
        jProgressBar1 = new javax.swing.JProgressBar();
        txtNome = new javax.swing.JTextField();
        txtTelefone = new javax.swing.JTextField();
        txtCPF = new javax.swing.JTextField();
        lblNome = new javax.swing.JLabel();
        lblTelefone = new javax.swing.JLabel();
        lblCPF = new javax.swing.JLabel();
        btnCadastrar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        lblBackground = new javax.swing.JLabel();

        jPasswordField1.setText("jPasswordField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        getContentPane().add(txtNome);
        txtNome.setBounds(50, 100, 360, 30);

        getContentPane().add(txtTelefone);
        txtTelefone.setBounds(50, 210, 360, 30);

        getContentPane().add(txtCPF);
        txtCPF.setBounds(50, 330, 360, 30);

        lblNome.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblNome.setForeground(new java.awt.Color(255, 255, 255));
        lblNome.setText("Nome Cliente:");
        getContentPane().add(lblNome);
        lblNome.setBounds(50, 50, 210, 30);

        lblTelefone.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblTelefone.setForeground(new java.awt.Color(255, 255, 255));
        lblTelefone.setText("Telefone Cliente:");
        getContentPane().add(lblTelefone);
        lblTelefone.setBounds(50, 160, 190, 30);

        lblCPF.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblCPF.setForeground(new java.awt.Color(255, 255, 255));
        lblCPF.setText("CPF Cliente");
        getContentPane().add(lblCPF);
        lblCPF.setBounds(50, 270, 190, 30);

        btnCadastrar.setText("Cadastrar");
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCadastrar);
        btnCadastrar.setBounds(190, 390, 100, 30);

        btnVoltar.setText("<-");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        getContentPane().add(btnVoltar);
        btnVoltar.setBounds(400, 10, 60, 30);

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\Rest_Cuisine_Clean (1).png"));
        lblBackground.setText("");
        getContentPane().add(lblBackground);
        lblBackground.setBounds(-3, -4, 470, 450);

        setSize(480, 480);
        setLocationRelativeTo(null);
    }

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {
        String nomeCliente, telefoneCliente, cpfCliente;

        nomeCliente = txtNome.getText();
        telefoneCliente = txtTelefone.getText();
        cpfCliente = txtCPF.getText();

        Cliente cliente = new Cliente(nomeCliente, telefoneCliente, cpfCliente);

        InsertCliente insertCliente = new InsertCliente();
        insertCliente.insertCliente(cliente, conn);

        txtNome.setText("");
        txtCPF.setText("");
        txtTelefone.setText("");
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        ClientesFrame clientesFrame = new ClientesFrame(conn);
        clientesFrame.setVisible(true);
        this.dispose();
    }

    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblCPF;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JTextField txtCPF;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtTelefone;
}
