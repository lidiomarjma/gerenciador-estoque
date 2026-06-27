package com.estoque;

import java.util.ArrayList;
import java.util.List;

public class EstoqueRepository {
  private List<Produto> listaProdutos = new ArrayList<>();

  // C - Create
  public void salvar(Produto produto) {
    listaProdutos.add(produto);
  }

  // 🌟 ADICIONE ESSE MÉTODO AQUI QUE ESTAVA FALTANDO:
  public List<Produto> listarTodos() {
    return listaProdutos;
  }

  // R - Read
  public Produto buscarPorId(int id) {
    for (Produto p : listaProdutos) {
      if (p.getId() == id) {
        return p;
      }
    }
    return null;
  }
}
