package ejercicio3;

// Interfaz
interface Corredor {

    void correr();
}

/*
 * ERROR INTENCIONAL:
 * La clase implementa la interfaz Corredor,
 * pero no implementa el método correr().
 */

// class Atleta implements Corredor {
// }

/*
 * EXPLICACIÓN:
 * Java genera el error:
 *
 * "Atleta is not abstract and does not override abstract method correr()"
 *
 * Esto ocurre porque una interfaz funciona como un contrato.
 * Toda clase que implemente la interfaz está obligada
 * a programar todos sus métodos.
 *
 * Si no se desea implementar el método todavía,
 * la clase debe declararse como abstract.
 */

public class ErrorInterfaz {

    public static void main(String[] args) {

        System.out.println(
            "Revisa el código comentado para observar el error de implementación."
        );
    }
}