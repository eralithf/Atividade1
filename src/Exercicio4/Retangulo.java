package Exercicio4;

public class Retangulo {
    private double comprimento;
    private double largura;

    public Retangulo(double comprimento, double largura) {
        if (comprimento < 0 || largura < 0) {
            throw new IllegalArgumentException("Valores não podem ser negativos.");
        }
        this.comprimento = comprimento;
        this.largura = largura;
    }

    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        if (comprimento < 0) {
            throw new IllegalArgumentException("O comprimento não pode ser negativo.");
        }
        this.comprimento = comprimento;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        if (largura < 0) {
            throw new IllegalArgumentException("A largura não pode ser negativa.");
        }
        this.largura = largura;
    }

    public double calcularArea() {
        return largura * comprimento;
    }

    public double calcularPerimetro() {
        return 2 * (largura + comprimento);
    }

    public void exibirDados() {
        System.out.println("Comprimento: " + comprimento);
        System.out.println("Largura: " + largura);
        System.out.printf("Área: %.2f\n", calcularArea());
        System.out.printf("Perímetro: %.2f\n", calcularPerimetro());
    }
}

