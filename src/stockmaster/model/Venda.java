package stockmaster.model;

import java.math.BigDecimal;

public class Venda {
    private int id;
    private String produto;
    private BigDecimal precoUnitario;
    private int quantidade;

    public Venda(int id, Produto produto, int quantidade) {
        this.id = id;
        this.produto = produto.getNome();
        this.precoUnitario = produto.getPreco();
        this.quantidade = quantidade;
    }

    public int getId() { return id; }
    public String getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public BigDecimal getTotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
