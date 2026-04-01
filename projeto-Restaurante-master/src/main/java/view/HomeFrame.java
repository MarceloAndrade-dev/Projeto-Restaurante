package view;

import view.adm.AdmFrame;
import view.clientes.ClientesFrame;
import view.servico.ServicoFrame;
import model.Conexao;
import java.sql.Connection;

/**
 *
 * @author Marce
 */
public class HomeFrame extends javax.swing.JFrame {
    private final Connection conn;

    public HomeFrame() {
        conn = Conexao.getConn();
        initComponents();
    }

    private void initComponents() {

        btnClientes = new javax.swing.JButton();
        btnAdm = new javax.swing.JButton();
        btnServicos = new javax.swing.JButton();
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        btnClientes.setText("Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });
        getContentPane().add(btnClientes);
        btnClientes.setBounds(245, 10, 80, 23);

        btnAdm.setText("Administração");
        btnAdm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdmActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdm);
        btnAdm.setBounds(108, 10, 120, 23);

        btnServicos.setText("Serviços");
        btnServicos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnServicosActionPerformed(evt);
            }
        });
        getContentPane().add(btnServicos);
        btnServicos.setBounds(10, 10, 80, 23);

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\Rest_Cuisine_resized_337x254.png")); // NOI18N
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, -20, 340, 290);

        setSize(350, 280);
        setLocationRelativeTo(null);
    }

    private void btnServicosActionPerformed(java.awt.event.ActionEvent evt) {
        ServicoFrame servicosFrame = new ServicoFrame(conn);
        servicosFrame.setVisible(true);
        servicosFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnAdmActionPerformed(java.awt.event.ActionEvent evt) {
        AdmFrame admFrame = new AdmFrame(conn);
        admFrame.setVisible(true);
        admFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {
        ClientesFrame clientesFrame = new ClientesFrame(conn);
        clientesFrame.setVisible(true);
        clientesFrame.setLocationRelativeTo(null);
        this.dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(HomeFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HomeFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HomeFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HomeFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HomeFrame().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnAdm;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnServicos;
    private javax.swing.JLabel lblBackground;
}
