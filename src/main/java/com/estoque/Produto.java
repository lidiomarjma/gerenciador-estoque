package com.estoque;

public class Produto {
  // Atributos privados (Princípio de Encapsulamento do mercado)
  private int id;
  private String nome;
  private double preco;
  private int quantidade;

  // Construtor: Para criar o produto com dados iniciais
  public Produto(int id, String nome, double preco, int quantidade) {
    this.id = id;
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;
  }

  // Regra de Negócio: Método profissional para dar entrada no estoque
  public void adicionarEstoque(int valor) {
    if (valor > 0) {
      this.quantidade += valor;
    }
  }

  // Regra de Negócio: Método profissional para dar saída (venda/perda)
  public boolean removerEstoque(int valor) {
    if (valor > 0 && this.quantidade >= valor) {
      this.quantidade -= valor;
      return true; // Sucesso
    }
    return false; // Falha (Estoque insuficiente ou valor inválido)
  }

  // Getters (Para podermos ler os dados em outras partes do sistema)
  public int getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }

  public double getPreco() {
    return preco;
  }

  public int getQuantidade() {
    return quantidade;
  }
}
