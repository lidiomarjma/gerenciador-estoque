package com.estoque;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Diz ao Spring que esta classe responde a requisições HTTP na internet
@RequestMapping("/api/produtos") // Define a URL base: http://localhost:8080/api/produtos
@CrossOrigin(origins = "*") // Permite que nosso futuro Front-end se conecte aqui sem erros de segurança
public class ProdutoController {

  // Criamos uma instância única do nosso repositório
  private final EstoqueRepository repository = new EstoqueRepository();

  // Construtor para inicializar o estoque com alguns produtos de teste por padrão
  public ProdutoController() {
    repository.salvar(new Produto(1, "Hambúrguer Artesanal", 25.90, 10));
    repository.salvar(new Produto(2, "Batata Frita", 12.00, 20));
    repository.salvar(new Produto(3, "Refrigerante Lata", 6.00, 50));
  }

  // R - Read: Método que lista todos os produtos no formato JSON quando acessado
  // via GET
  @GetMapping
  public List<Produto> listar() {
    return repository.listarTodos();
  }
}
