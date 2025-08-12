package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pessoa {
  private String nome;
  private LocalDate dataNascimento;

  public Pessoa(String nome, LocalDate dataNascimento) {
    this.nome = nome;
    this.dataNascimento = dataNascimento;
  }

  public String getNome() {
    return this.nome;
  }

  public LocalDate getDataNascimento() {
    return this.dataNascimento;
  }

  public String getDataNascimentoFormatada() {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    return this.dataNascimento.format(formatter);
  }
}