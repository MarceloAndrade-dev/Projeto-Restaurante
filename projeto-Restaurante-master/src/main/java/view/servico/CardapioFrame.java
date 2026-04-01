package view.servico;

import model.SelectCardapio;

import java.sql.Connection;
import java.util.List;

public class CardapioFrame extends javax.swing.JFrame {

    private final Connection conn;

    public CardapioFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        List<Object[]> selectCardapio = SelectCardapio.selectCardapio(conn);

        lblMenu1 = new javax.swing.JLabel();
        lblMenu2 = new javax.swing.JLabel();
        lblMenu3 = new javax.swing.JLabel();
        lblMenu4 = new javax.swing.JLabel();
        lblMenu5 = new javax.swing.JLabel();
        lblPreco1 = new javax.swing.JLabel();
        lblPreco2 = new javax.swing.JLabel();
        lblPreco3 = new javax.swing.JLabel();
        lblPreco4 = new javax.swing.JLabel();
        lblPreco5 = new javax.swing.JLabel();
        lblBackground = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        lblMenu1.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblMenu1.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu1.setText(String.valueOf(selectCardapio.get(0)[0]));
        getContentPane().add(lblMenu1);
        lblMenu1.setBounds(70, 170, 150, 30);

        lblMenu2.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblMenu2.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu2.setText(String.valueOf(selectCardapio.get(1)[0]));
        getContentPane().add(lblMenu2);
        lblMenu2.setBounds(70, 220, 150, 30);

        lblMenu3.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblMenu3.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu3.setText(String.valueOf(selectCardapio.get(2)[0]));
        getContentPane().add(lblMenu3);
        lblMenu3.setBounds(70, 270, 150, 30);

        lblMenu4.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblMenu4.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu4.setText(String.valueOf(selectCardapio.get(3)[0]));
        getContentPane().add(lblMenu4);
        lblMenu4.setBounds(70, 370, 150, 30);

        lblMenu5.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        lblMenu5.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu5.setText(String.valueOf(selectCardapio.get(4)[0]));
        getContentPane().add(lblMenu5);
        lblMenu5.setBounds(70, 320, 150, 30);

        lblPreco1.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPreco1.setForeground(new java.awt.Color(255, 255, 255));
        lblPreco1.setText(String.valueOf(selectCardapio.get(0)[1]) + ".00R$");
        getContentPane().add(lblPreco1);
        lblPreco1.setBounds(250, 160, 70, 50);

        lblPreco2.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPreco2.setForeground(new java.awt.Color(255, 255, 255));
        lblPreco2.setText(String.valueOf(selectCardapio.get(1)[1]) + ".00R$");
        getContentPane().add(lblPreco2);
        lblPreco2.setBounds(250, 210, 70, 50);

        lblPreco3.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPreco3.setForeground(new java.awt.Color(255, 255, 255));
        lblPreco3.setText(String.valueOf(selectCardapio.get(2)[1]) + ".00R$");
        getContentPane().add(lblPreco3);
        lblPreco3.setBounds(250, 260, 70, 50);

        lblPreco4.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPreco4.setForeground(new java.awt.Color(255, 255, 255));
        lblPreco4.setText(String.valueOf(selectCardapio.get(3)[1]) + ".00R$");
        getContentPane().add(lblPreco4);
        lblPreco4.setBounds(250, 360, 70, 50);

        lblPreco5.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPreco5.setForeground(new java.awt.Color(255, 255, 255));
        lblPreco5.setText(String.valueOf(selectCardapio.get(4)[1]) + ".00R$");
        getContentPane().add(lblPreco5);
        lblPreco5.setBounds(250, 310, 70, 50);

        btnVoltar.setText("<-");
        btnVoltar.setFont(new java.awt.Font("Palatino Linotype", 0, 18));
        btnVoltar.setBounds(10, 10, 60, 20);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        getContentPane().add(btnVoltar);

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\fundoCardapio.jpg")); // NOI18N
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, -50, 400, 700);

        setSize(416, 460);
        setLocationRelativeTo(null);
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        new ServicoFrame(conn).setVisible(true);
        this.dispose();
    }

    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblMenu1;
    private javax.swing.JLabel lblMenu2;
    private javax.swing.JLabel lblMenu3;
    private javax.swing.JLabel lblMenu4;
    private javax.swing.JLabel lblMenu5;
    private javax.swing.JLabel lblPreco1;
    private javax.swing.JLabel lblPreco2;
    private javax.swing.JLabel lblPreco3;
    private javax.swing.JLabel lblPreco4;
    private javax.swing.JLabel lblPreco5;
    private javax.swing.JButton btnVoltar;
}
