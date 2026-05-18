// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

public class Pet {
    String nome;
    String especie;
    String raca;
    int idade;
    double peso;


    public void apresentar() {
        System.out.println("Olá! Meu nome é " + nome + ", sou um " + especie + " da raça " + raca + ".");
        System.out.println("Tenho " + idade + " anos e peso " + peso + " kg.");
    }


    public void aniversario() {
        idade++;
        System.out.println("Parabéns, " + nome + "! Você completou " + idade + " anos!");
    }


    public void avaliarPeso(double pesoIdeal) {
        if (peso < pesoIdeal) {
            System.out.println(nome + " está abaixo do peso ideal (" + pesoIdeal + " kg).");
        } else if (peso > pesoIdeal) {
            System.out.println(nome + " está acima do peso ideal (" + pesoIdeal + " kg).");
        } else {
            System.out.println(nome + " está no peso ideal (" + pesoIdeal + " kg).");
        }
    }
}