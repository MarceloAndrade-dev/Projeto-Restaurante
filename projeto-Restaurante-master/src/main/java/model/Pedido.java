package model;

import java.util.Date;

public class Pedido {
    private int idPedido;
    private String nomeCliente;
    private String nomeItem;
    private Date dataPedido;
    private int mesa;
    private int quantidade;


    public Pedido(int idPedido, String nomeItem, int quantidade, int mesa) {
        this.idPedido = idPedido;
        this.nomeItem = nomeItem;
        quantidade = quantidade;
        mesa = mesa;
    }

    public Pedido(int idPedido, String nomeCliente, String nomeItem, Date dataPedido) {
        this.idPedido = idPedido;
        this.nomeCliente = nomeCliente;
        this.nomeItem = nomeItem;
        this.dataPedido = dataPedido;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getNomeItem() {
        return nomeItem;
    }

    public Date getDataPedido() {
        return dataPedido;
    }
}
