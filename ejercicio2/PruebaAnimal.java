package ejercicio2;

public class PruebaAnimal {

    public static void main(String[] args) {

        Pato pato = new Pato("Donald");

        System.out.println("--- Habilidades del Pato ---");

        pato.volar();
        pato.nadar();
    }
}