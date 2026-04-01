package view.servico;

import model.InsertPedido;
import model.SelectCardapio;

import javax.swing.*;
import java.sql.Connection;
import java.util.*;

public class CriarPedidoFrame extends javax.swing.JFrame {

    private final Connection conn;

    public CriarPedidoFrame(Connection conn) {
        this.conn = conn;
        initComponents();
    }

    @SuppressWarnings("unchecked")

    private void initComponents() {
        List<Object[]> selectCardapio = SelectCardapio.selectCardapio(conn);

        lblMesa = new javax.swing.JLabel();
        lblPrato = new javax.swing.JLabel();
        lblPrato1 = new javax.swing.JLabel();
        lblPrato2 = new javax.swing.JLabel();
        lblPrato3 = new javax.swing.JLabel();
        lblPrato4 = new javax.swing.JLabel();
        lblQnt = new javax.swing.JLabel();
        lblQnt1 = new javax.swing.JLabel();
        lblQnt2 = new javax.swing.JLabel();
        lblQnt3 = new javax.swing.JLabel();
        lblQnt4 = new javax.swing.JLabel();
        btnCriar = new javax.swing.JButton();
        combo1 = new javax.swing.JComboBox<>();
        combo2 = new javax.swing.JComboBox<>();
        combo3 = new javax.swing.JComboBox<>();
        combo4 = new javax.swing.JComboBox<>();
        combo5 = new javax.swing.JComboBox<>();
        txtPrato1 = new javax.swing.JTextField();
        txtPrato2 = new javax.swing.JTextField();
        txtPrato3 = new javax.swing.JTextField();
        txtPrato4 = new javax.swing.JTextField();
        txtPrato5 = new javax.swing.JTextField();
        comboMesa = new javax.swing.JComboBox<>();
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        lblMesa.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblMesa.setForeground(new java.awt.Color(255, 255, 255));
        lblMesa.setText("Mesa:");
        getContentPane().add(lblMesa);
        lblMesa.setBounds(220, 280, 46, 30);

        lblPrato.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPrato.setForeground(new java.awt.Color(255, 255, 255));
        lblPrato.setText("Prato:");
        getContentPane().add(lblPrato);
        lblPrato.setBounds(90, 50, 70, 30);

        lblPrato1.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPrato1.setForeground(new java.awt.Color(255, 255, 255));
        lblPrato1.setText("Prato:");
        getContentPane().add(lblPrato1);
        lblPrato1.setBounds(90, 100, 70, 30);

        lblPrato2.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPrato2.setForeground(new java.awt.Color(255, 255, 255));
        lblPrato2.setText("Prato:");
        getContentPane().add(lblPrato2);
        lblPrato2.setBounds(90, 140, 70, 40);

        lblPrato3.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPrato3.setForeground(new java.awt.Color(255, 255, 255));
        lblPrato3.setText("Prato:");
        getContentPane().add(lblPrato3);
        lblPrato3.setBounds(90, 190, 70, 30);

        lblPrato4.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblPrato4.setForeground(new java.awt.Color(255, 255, 255));
        lblPrato4.setText("Prato:");
        getContentPane().add(lblPrato4);
        lblPrato4.setBounds(90, 240, 70, 30);

        lblQnt.setBackground(new java.awt.Color(0, 0, 0));
        lblQnt.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblQnt.setForeground(new java.awt.Color(255, 255, 255));
        lblQnt.setText("Quantidade:");
        getContentPane().add(lblQnt);
        lblQnt.setBounds(330, 50, 110, 30);

        lblQnt1.setBackground(new java.awt.Color(0, 0, 0));
        lblQnt1.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblQnt1.setForeground(new java.awt.Color(255, 255, 255));
        lblQnt1.setText("Quantidade:");
        getContentPane().add(lblQnt1);
        lblQnt1.setBounds(330, 100, 110, 26);

        lblQnt2.setBackground(new java.awt.Color(0, 0, 0));
        lblQnt2.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblQnt2.setForeground(new java.awt.Color(255, 255, 255));
        lblQnt2.setText("Quantidade:");
        getContentPane().add(lblQnt2);
        lblQnt2.setBounds(330, 144, 110, 26);

        lblQnt3.setBackground(new java.awt.Color(0, 0, 0));
        lblQnt3.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblQnt3.setForeground(new java.awt.Color(255, 255, 255));
        lblQnt3.setText("Quantidade:");
        getContentPane().add(lblQnt3);
        lblQnt3.setBounds(330, 190, 100, 26);

        lblQnt4.setBackground(new java.awt.Color(0, 0, 0));
        lblQnt4.setFont(new java.awt.Font("Palatino Linotype", 0, 18)); // NOI18N
        lblQnt4.setForeground(new java.awt.Color(255, 255, 255));
        lblQnt4.setText("Quantidade:");
        getContentPane().add(lblQnt4);
        lblQnt4.setBounds(330, 240, 110, 26);

        btnCriar.setText("CriarPedido");
        btnCriar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCriarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCriar);
        btnCriar.setBounds(270, 360, 100, 23);

        combo1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"------------------------",String.valueOf(selectCardapio.get(0)[0]), String.valueOf(selectCardapio.get(1)[0])
                , String.valueOf(selectCardapio.get(2)[0]), String.valueOf(selectCardapio.get(3)[0]), String.valueOf(selectCardapio.get(4)[0])}));

        getContentPane().add(combo1);
        combo1.setBounds(160, 50, 135, 20);

        combo2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"------------------------",String.valueOf(selectCardapio.get(0)[0]), String.valueOf(selectCardapio.get(1)[0])
                , String.valueOf(selectCardapio.get(2)[0]), String.valueOf(selectCardapio.get(3)[0]), String.valueOf(selectCardapio.get(4)[0])}));
        getContentPane().add(combo2);
        combo2.setBounds(160, 100, 135, 20);

        combo3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"------------------------",String.valueOf(selectCardapio.get(0)[0]), String.valueOf(selectCardapio.get(1)[0])
                , String.valueOf(selectCardapio.get(2)[0]), String.valueOf(selectCardapio.get(3)[0]), String.valueOf(selectCardapio.get(4)[0])}));
        getContentPane().add(combo3);
        combo3.setBounds(160, 140, 135, 20);

        combo4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"------------------------",String.valueOf(selectCardapio.get(0)[0]), String.valueOf(selectCardapio.get(1)[0])
                , String.valueOf(selectCardapio.get(2)[0]), String.valueOf(selectCardapio.get(3)[0]), String.valueOf(selectCardapio.get(4)[0])}));
        getContentPane().add(combo4);
        combo4.setBounds(160, 190, 135, 20);

        combo5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"------------------------",String.valueOf(selectCardapio.get(0)[0]), String.valueOf(selectCardapio.get(1)[0])
                , String.valueOf(selectCardapio.get(2)[0]), String.valueOf(selectCardapio.get(3)[0]), String.valueOf(selectCardapio.get(4)[0])}));
        getContentPane().add(combo5);
        combo5.setBounds(160, 240, 135, 20);

        getContentPane().add(txtPrato1);
        txtPrato1.setBounds(470, 50, 64, 25);
        getContentPane().add(txtPrato2);
        txtPrato2.setBounds(470, 100, 64, 25);
        getContentPane().add(txtPrato3);
        txtPrato3.setBounds(470, 140, 64, 25);
        getContentPane().add(txtPrato4);
        txtPrato4.setBounds(470, 190, 64, 25);
        getContentPane().add(txtPrato5);
        txtPrato5.setBounds(470, 240, 64, 25);
        txtPrato1.setHorizontalAlignment(JTextField.RIGHT);
        txtPrato2.setHorizontalAlignment(JTextField.RIGHT);
        txtPrato3.setHorizontalAlignment(JTextField.RIGHT);
        txtPrato4.setHorizontalAlignment(JTextField.RIGHT);
        txtPrato5.setHorizontalAlignment(JTextField.RIGHT);

        btnVoltar = new javax.swing.JButton("<-");
        btnVoltar.setBounds(10, 10, 50, 30);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        getContentPane().add(btnVoltar);


        comboMesa.setModel(new javax.swing.DefaultComboBoxModel<>(new Integer[] { 1, 2, 3, 4, 5}));
        getContentPane().add(comboMesa);
        comboMesa.setBounds(318, 280, 80, 20);

        lblBackground.setIcon(new javax.swing.ImageIcon("C:\\Users\\Marce\\OneDrive\\Desktop\\cuisine\\criarPedidoBackground.png")); // NOI18N
        getContentPane().add(lblBackground);
        lblBackground.setBounds(0, 0, 626, 420);

        setSize(640, 425);
        setLocationRelativeTo(null);
    }// </editor-fold>

    public String testCombo(JComboBox<String> combo) {
        String selected = (String) combo.getSelectedItem();
        if (!selected.equals("------------------------")) {
            return selected;
        } else {
            return null;
        }
    }

    private int testQuantidade(JTextField campo) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) return 0;
        try {
            int valor = Integer.parseInt(texto);
            return valor > 0 ? valor : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void btnCriarActionPerformed(java.awt.event.ActionEvent evt) {

        String p1 = testCombo(combo1);
        String p2 = testCombo(combo2);
        String p3 = testCombo(combo3);
        String p4 = testCombo(combo4);
        String p5 = testCombo(combo5);

        List<String> pedido = new ArrayList<>();

        pedido.add(p1);
        pedido.add(p2);
        pedido.add(p3);
        pedido.add(p4);
        pedido.add(p5);

        pedido.removeIf(Objects::isNull);

        int mesa = (Integer) comboMesa.getSelectedItem();

        int q1 = testQuantidade(txtPrato1);
        int q2 = testQuantidade(txtPrato2);
        int q3 = testQuantidade(txtPrato3);
        int q4 = testQuantidade(txtPrato4);
        int q5 = testQuantidade(txtPrato5);

        List<Integer> quantidade = new ArrayList<>();

        quantidade.add(q1);
        quantidade.add(q2);
        quantidade.add(q3);
        quantidade.add(q4);
        quantidade.add(q5);

        quantidade.removeIf(valor -> valor == 0);

        InsertPedido.insertPedido(pedido,conn,mesa,quantidade);
        JOptionPane.showMessageDialog(null, "Pedido Realizado Com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        new ServicoFrame(conn).setVisible(true);
        this.dispose();
    }

    private javax.swing.JButton btnCriar;
    private javax.swing.JComboBox<String> combo1;
    private javax.swing.JComboBox<String> combo2;
    private javax.swing.JComboBox<String> combo3;
    private javax.swing.JComboBox<String> combo4;
    private javax.swing.JComboBox<String> combo5;
    private javax.swing.JComboBox<Integer> comboMesa;
    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblMesa;
    private javax.swing.JLabel lblPrato;
    private javax.swing.JLabel lblPrato1;
    private javax.swing.JLabel lblPrato2;
    private javax.swing.JLabel lblPrato3;
    private javax.swing.JLabel lblPrato4;
    private javax.swing.JLabel lblQnt;
    private javax.swing.JLabel lblQnt1;
    private javax.swing.JLabel lblQnt2;
    private javax.swing.JLabel lblQnt3;
    private javax.swing.JLabel lblQnt4;
    private javax.swing.JTextField txtPrato1;
    private javax.swing.JTextField txtPrato2;
    private javax.swing.JTextField txtPrato3;
    private javax.swing.JTextField txtPrato4;
    private javax.swing.JTextField txtPrato5;
    private javax.swing.JButton btnVoltar;

}