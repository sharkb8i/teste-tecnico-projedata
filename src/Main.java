import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import entities.Funcionario;

public class Main {

  protected static List<Funcionario> inserirFuncionarios() {
    String[][] dados = {
        {"Maria", "2000-10-18", "2099.44", "Operador"},
        {"João", "1990-05-12", "2284.38", "Operador"},
        {"Caio", "1961-05-02", "9836.14", "Coordenador"},
        {"Miguel", "1988-10-14", "19119.88", "Diretor"},
        {"Alice", "1995-01-05", "2234.68", "Recepcionista"},
        {"Heitor", "1999-11-19", "1582.72", "Operador"},
        {"Arthur", "1993-03-31", "4071.84", "Contador"},
        {"Laura", "1994-07-08", "3017.45", "Gerente"},
        {"Heloísa", "2003-05-24", "1606.85", "Eletricista"},
        {"Helena", "1996-09-02", "2799.93", "Gerente"},
    };

    List<Funcionario> lista = new ArrayList<>();
    for (String[] f : dados) {
      lista.add(new Funcionario.Builder()
        .nome(f[0])
        .dataNascimento(LocalDate.parse(f[1]))
        .salario(new BigDecimal(f[2]))
        .funcao(f[3])
        .build()
      );
    }
    return lista;
  }

  public static void main(String[] args) throws UnsupportedEncodingException {
    Map<String, List<Funcionario>> funcionariosFuncao = new HashMap<String, List<Funcionario>>();

    // ADICIONA FUNCIONARIOS
    List<Funcionario> funcionarios = inserirFuncionarios();
    
    // REMOVE "JOAO"
    funcionarios.removeIf(f -> f.getNome().equals("João"));

    System.out.println("Imprimir todos os funcionarios:");
    funcionarios.forEach(System.out::print);

    // AUMENTO DE SALARIO 10% + AGRUPAR FUNCIONARIOS POR FUNCAO
    funcionarios.forEach(f -> {
      f.darAumento(10);
      funcionariosFuncao
        .computeIfAbsent(f.getFuncao(), k -> new ArrayList<>())
        .add(f);
    });
    System.out.println("\nFuncionarios agrupados por funcao: ");
    funcionarios.forEach(System.out::print);

    // FUNCIONARIOS QUE FAZEM ANV. MÊS 10 E 12
    System.out.println("\nFuncionarios que fazem aniversario no mes 10 e 12:");
    funcionarios.forEach(f -> {
      if (f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12) {
        System.out.print(f.toString());
      }
    });

    // FUNCIONARIO MAIS VELHO
    Funcionario maisVelho = funcionarios.stream()
      .min(Comparator.comparing(Funcionario::getDataNascimento))
      .orElse(null);

    if (maisVelho != null) {
      LocalDate hoje = LocalDate.now();
      int idade = Period.between(maisVelho.getDataNascimento(), hoje).getYears();

      System.out.println("\nFuncionario com maior idade:");
      System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + idade + " anos");
    }

    // FUNCIONARIOS POR ORDEM ALFABETICA
    System.out.println("\nFuncionarios por ordem alfabetica: ");
    funcionarios.sort(Comparator.comparing(Funcionario::getNome));
    funcionarios.forEach(System.out::print);

    // TOTAL DOS SALARIOS DOS FUNCIONARIOS
    BigDecimal totalSalarios = funcionarios.stream()
      .map(Funcionario::getSalario)
      .reduce(BigDecimal.ZERO, BigDecimal::add);

    NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    System.out.println("\nTotal dos salarios dos funcionarios: " + nf.format(totalSalarios));

    // SALARIOS MINIMOS
    System.out.println();
    funcionarios.forEach(f -> {
      BigDecimal salariosMinimos = f.getSalario()
        .divide(BigDecimal.valueOf(1212), 2, RoundingMode.HALF_UP);
      System.out.println("Nome: " + f.getNome() + ", Salarios Minimos: " + salariosMinimos);
    });
  }
}