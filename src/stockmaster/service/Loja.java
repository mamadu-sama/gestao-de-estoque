package stockmaster.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import stockmaster.model.Categoria;
import stockmaster.model.Produto;
import stockmaster.model.Venda;

public class Loja {
    private Set<Categoria> categorias = new HashSet<>();
    private List<Produto> produtos = new ArrayList<>();
    private List<Venda> vendas = new ArrayList<>();
    private int proximoProduto = 1;
    private int proximaVenda = 1;

    public boolean registarCategoria(String nome) {
        if (nome.trim().isEmpty()) return false;
        return categorias.add(new Categoria(nome));
    }

    public boolean registarProduto(String nome, String categoria, BigDecimal preco, int stock) {
        Categoria c = new Categoria(categoria);
        if (!categorias.contains(c) || nome.trim().isEmpty() || preco.signum() <= 0 || stock < 0) return false;
        produtos.add(new Produto(proximoProduto++, nome.trim(), c, preco, stock));
        return true;
    }

    public List<Categoria> listarCategorias() { return new ArrayList<>(categorias); }
    public List<Produto> listarProdutos() { return new ArrayList<>(produtos); }
    public List<Venda> listarVendas() { return new ArrayList<>(vendas); }

    public List<Produto> pesquisar(String termo) {
        List<Produto> encontrados = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.getNome().toLowerCase(java.util.Locale.ROOT).contains(termo.toLowerCase(java.util.Locale.ROOT))) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }

    public boolean reporStock(int id, int quantidade) {
        for (Produto p : produtos) {
            if (p.getId() == id) return p.repor(quantidade);
        }
        return false;
    }

    public boolean vender(int id, int quantidade) {
        for (Produto p : produtos) {
            if (p.getId() == id && p.retirar(quantidade)) {
                vendas.add(new Venda(proximaVenda++, p, quantidade));
                return true;
            }
        }
        return false;
    }

    public BigDecimal totalVendas() {
        BigDecimal total = BigDecimal.ZERO;
        for (Venda v : vendas) total = total.add(v.getTotal());
        return total;
    }

    public BigDecimal valorStock() {
        BigDecimal total = BigDecimal.ZERO;
        for (Produto p : produtos) {
            total = total.add(p.getPreco().multiply(BigDecimal.valueOf(p.getStock())));
        }
        return total;
    }
}
