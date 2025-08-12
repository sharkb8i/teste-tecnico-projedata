package entities;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class Funcionario extends Pessoa {

  private BigDecimal salario;
  private String funcao;

  private Funcionario(Builder builder) {
    super(builder.nome, builder.dataNascimento);
    this.salario = builder.salario;
    this.funcao = builder.funcao;
  }

  public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
    super(nome, dataNascimento);
    this.salario = salario;
    this.funcao = funcao;
  }

  public BigDecimal getSalario() {
    return this.salario;
  }

  public String getSalarioFormatado() {
    NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    return nf.format(this.salario);
  }

  public String getFuncao() {
    return this.funcao;
  }

  public void darAumento(Integer porcentagem) {
    BigDecimal aumento = this.salario.multiply(BigDecimal.valueOf(porcentagem)).divide(BigDecimal.valueOf(100));
    this.salario = this.salario.add(aumento);
  }

  @Override
  public String toString() {
    return "Nome: " + this.getNome() + ", Data de Nascimento: " + this.getDataNascimentoFormatada()
      + ", Salario: " + this.getSalarioFormatado() + ", Funcao: " + this.getFuncao() + "\n";
  }

  public static class Builder {
    private String nome;
    private LocalDate dataNascimento;
    private BigDecimal salario;
    private String funcao;

    public Builder nome(String nome) { this.nome = nome; return this; }
    public Builder dataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; return this; }
    public Builder salario(BigDecimal salario) { this.salario = salario; return this; }
    public Builder funcao(String funcao) { this.funcao = funcao; return this; }

    public Funcionario build() { return new Funcionario(this); }
  }
}