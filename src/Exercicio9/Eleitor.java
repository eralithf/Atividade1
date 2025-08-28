package Exercicio9;

import java.time.LocalDate;

public class Eleitor {
    private String nome;
    private int anoNascimento;

    public Eleitor(String nome, int anoNascimento) {
        int anoAtual = LocalDate.now().getYear();
        if (anoNascimento > anoAtual) {
            throw new IllegalArgumentException("Ano de nascimento inválido.");
        }
        this.nome = nome;
        this.anoNascimento = anoNascimento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        int anoAtual = LocalDate.now().getYear();
        if (anoNascimento > anoAtual) {
            throw new IllegalArgumentException("Ano de nascimento inválido.");
        }
        this.anoNascimento = anoNascimento;
    }

    public String calcularTipoEleitor() {
        int idade = LocalDate.now().getYear() - anoNascimento;
        if (idade < 16) {
            return "Não eleitor";
        } else if (idade < 18 || idade > 70) {
            return "Eleitor facultativo";
        } else {
            return "Eleitor obrigatório";
        }
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Ano de Nascimento: " + anoNascimento);
        System.out.println("Tipo de Eleitor: " + calcularTipoEleitor());
    }
}

