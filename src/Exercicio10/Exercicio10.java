package Exercicio10;

public class    Exercicio10 {
    public static void main(String[] args) {
        Funcionario f = new Funcionario("Mariana", 3500.00, 2);
        f.exibirDados();
        double novoSalario = f.calcularAumento(10);
        System.out.printf("Salário após aumento de 10%%: %.2f\n", novoSalario);
    }
}

