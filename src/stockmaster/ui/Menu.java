package stockmaster.ui;

import java.math.BigDecimal;
import java.util.Scanner;
import java.util.List;
import stockmaster.model.*;
import stockmaster.service.Loja;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private Loja loja = new Loja();

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n=== STOCKMASTER CLI | v1.0 ===");
            System.out.println("1. Registar categoria\n2. Listar categorias\n3. Registar produto\n4. Listar produtos\n5. Pesquisar produto\n6. Repor stock\n7. Registar venda\n8. Histórico de vendas\n9. Resumo financeiro\n0. Sair");
            opcao = inteiro("Escolha uma opção: ");
            switch (opcao) {
                case 1: mensagem(loja.registarCategoria(texto("Categoria: "))); break;
                case 2: for (Categoria c : loja.listarCategorias()) System.out.println(c.getNome()); break;
                case 3: registarProduto(); break;
                case 4: mostrarProdutos(loja.listarProdutos()); break;
                case 5: mostrarProdutos(loja.pesquisar(texto("Pesquisar: "))); break;
                case 6: mensagem(loja.reporStock(inteiro("ID: "), inteiro("Quantidade: "))); break;
                case 7: mensagem(loja.vender(inteiro("ID: "), inteiro("Quantidade: "))); break;
                case 8: mostrarVendas(); break;
                case 9: System.out.println("Receita: " + moeda(loja.totalVendas()) + " | Valor de stock: " + moeda(loja.valorStock())); break;
                case 0: System.out.println("Até breve!"); break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        scanner.close();
    }

    private void registarProduto() {
        String nome = texto("Nome: ");
        String categoria = texto("Categoria existente: ");
        BigDecimal preco = decimal("Preço: ");
        int stock = inteiro("Stock inicial: ");
        mensagem(loja.registarProduto(nome, categoria, preco, stock));
    }

    private void mostrarProdutos(List<Produto> produtos) {
        if (produtos.isEmpty()) System.out.println("Nenhum produto encontrado.");
        for (Produto p : produtos) {
            System.out.println(p.getId() + " | " + p.getNome() + " | " + p.getCategoria().getNome() + " | " + moeda(p.getPreco()) + " | Stock: " + p.getStock());
        }
    }

    private void mostrarVendas() {
        if (loja.listarVendas().isEmpty()) System.out.println("Nenhuma venda.");
        for (Venda v : loja.listarVendas()) {
            System.out.println(v.getId() + " | " + v.getProduto() + " x " + v.getQuantidade() + " | " + moeda(v.getTotal()));
        }
    }

    private String texto(String pergunta) {
        System.out.print(pergunta);
        return scanner.nextLine().trim();
    }

    private int inteiro(String pergunta) {
        System.out.print(pergunta);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Introduza um inteiro válido: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private BigDecimal decimal(String pergunta) {
        while (true) {
            String valor = texto(pergunta).replace(',', '.');
            // Aceita até 9 dígitos inteiros e 2 casas decimais.
            if (valor.matches("[0-9]{1,9}(\\.[0-9]{1,2})?")) {
                return new BigDecimal(valor).setScale(2);
            }
            System.out.println("Preço inválido. Exemplo: 19,99");
        }
    }

    private String moeda(BigDecimal valor) { return valor.setScale(2).toPlainString().replace('.', ',') + " EUR"; }
    private void mensagem(boolean sucesso) { System.out.println(sucesso ? "Operação concluída." : "Operação recusada: verifique os dados."); }
}
