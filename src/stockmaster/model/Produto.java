package stockmaster.model;

import java.math.BigDecimal;

public class Produto {
    private int id;
    private String nome;
    private Categoria categoria;
    private BigDecimal preco;
    private int stock;

    public Produto(int id, String nome, Categoria categoria, BigDecimal preco, int stock) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public Categoria getCategoria() { return categoria; }
    public BigDecimal getPreco() { return preco; }
    public int getStock() { return stock; }

    public boolean repor(int quantidade) {
        if (quantidade <= 0 || quantidade > Integer.MAX_VALUE - stock) return false;
        stock += quantidade;
        return true;
    }

    public boolean retirar(int quantidade) {
        if (quantidade <= 0 || quantidade > stock) return false;
        stock -= quantidade;
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Produto)) return false;
        Produto outro = (Produto) obj;
        return id == outro.id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }
}
