import java.util.Scanner;

public class Kaprekar {

    /* Devuelve true si el número es de Kaprekar */
    public static boolean esKaprekar(int numero) {
        long cuadrado = (long) numero * numero; // long porque 65535² no cabe en int
        boolean kaprekar = false;

        // Probamos a partir el cuadrado en todas las posiciones posibles
        for (long divisor = 10; divisor / 10 <= cuadrado; divisor = divisor * 10) {
            long izquierda = cuadrado / divisor;
            long derecha = cuadrado % divisor;
            // La parte derecha no puede ser 0 (la izquierda sí)
            if (derecha > 0 && izquierda + derecha == numero) {
                kaprekar = true;
            }
        }
        return kaprekar;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero = teclado.nextInt();
        while (numero != 0) {
            if (esKaprekar(numero)) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
            numero = teclado.nextInt();
        }
    }
}
