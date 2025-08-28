package Exercicio10;

public class Funcionario {
    private String nome;
    private double salario;
    private int numFilhos;

    public Funcionario(String nome, double salario, int numFilhos) {
        if (salario < 0 || numFilhos < 0) {
            throw new IllegalArgumentException("Salário e número de filhos não podem ser negativos.");
        }
        this.nome = nome;
        this.salario = salario;
        this.numFilhos = numFilhos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("Salário não pode ser negativo.");
        }
        this.salario = salario;
    }

    public int getNumFilhos() {
        return numFilhos;
    }

    public void setNumFilhos(int numFilhos) {
        if (numFilhos < 0) {
            throw new IllegalArgumentException("Número de filhos não pode ser negativo.");
        }
        this.numFilhos = numFilhos;
    }

    public double calcularAumento(double porcentagem) {
        return salario * (1 + porcentagem / 100);
    }

    public double calcularINSS() {
        if (salario <= 2545.00) {
            return salario * 0.06;
        } else {
            return salario * 0.10;
        }
    }

    public double calcularParcelaIR() {
        double base = salario;
        if (base <= 1903.98) {
            return 0;
        } else if (base <= 2826.65) {
            return base * 0.075 - 142.80;
        } else if (base <= 3751.05) {
            return base * 0.15 - 354.80;
        } else if (base <= 4664.68) {
            return base * 0.225 - 636.13;
        } else {
            return base * 0.275 - 869.36;
        }
    }

    public double calcularIRPF() {
        double ir = calcularParcelaIR() - (545.00 * numFilhos);
        return ir < 0 ? 0 : ir;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.printf("Salário: %.2f\n", salario);
        System.out.println("Número de filhos: " + numFilhos);
        System.out.printf("INSS: %.2f\n", calcularINSS());
        System.out.printf("Parcela IR: %.2f\n", calcularParcelaIR());
        System.out.printf("IRPF: %.2f\n", calcularIRPF());
    }
}

