// Nome: Luca Barbosa Rodrigues
// Matrícula: 1252211620889

public class App {
    public static void main(String[] args) {
        System.out.println();

        Pet pet = new Pet();
        pet.nome = "Rex";
        pet.especie = "cachorro";
        pet.raca = "Labrador";
        pet.idade = 3;
        pet.peso = 28.5;

        pet.apresentar();
        pet.avaliarPeso(30.0);
    }
}