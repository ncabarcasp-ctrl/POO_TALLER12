package ejercicio1;

public class PruebaPersona {

    public static void main(String[] args) {

        Persona persona = new Persona("Natalia", "Ingeniera de Software");

        System.out.println("--- Acciones de la Persona ---");

        persona.hablar();
        persona.trabajar();
    }
}