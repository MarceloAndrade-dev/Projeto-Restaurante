package model;

public class Cardapio {

    int id;
    String prato;
    int preco;

    public Cardapio(int id, int preco, String prato) {
        this.id = id;
        this.preco = preco;
        this.prato = prato;
    }

    public Cardapio(String prato, int preco) {
        this.prato = prato;
        this.preco = preco;
    }

    public String getPrato() {
        return prato;
    }

    public void setPrato(String prato) {
        this.prato = prato;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}



