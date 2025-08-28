package Exercicio1;

public class Pessoa {

    private String nome;
    private double peso;
    private double altura;
    private char sexo; // 'M' ou 'F'


    public Pessoa(String nome, double peso, double altura, char sexo) {
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
        this.sexo = sexo;
    }


    public double calcularIMC() {
        return peso / (altura * altura);
    }


    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Sexo: " + sexo);
        System.out.printf("IMC: %.2f\n", calcularIMC());
    }


    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public char getSexo() { return sexo; }
    public void setSexo(char sexo) { this.sexo = sexo; }
}

