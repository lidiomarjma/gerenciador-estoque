package com.estoque;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class App {
  public static void main(String[] args) {
    System.out.println("--- Inicializando Servidor de Estoque Web ---");
    // Esta linha mágica ativa o Tomcat embutido e trava o servidor aberto na porta
    // 8080
    SpringApplication.run(App.class, args);
  }
}
