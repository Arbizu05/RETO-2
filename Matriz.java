import java.util.Random;
import java.util.Scanner;

public class Matriz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = pedirNumero(sc, "Tamaño de la matriz: ", 1, 100);
        int[][] matriz = new int[n][n];

        rellenarMatriz(matriz);
        mostrarMatriz(matriz);

        int x = pedirNumero(sc, "Coordenada X (columna 0-" + (n - 1) + "): ", 0, n - 1);
        int y = pedirNumero(sc, "Coordenada Y (fila 0-" + (n - 1) + "): ", 0, n - 1);

        String resultado = clasificar(matriz, x, y);
        System.out.println("El valor " + matriz[y][x] + " en (" + x + "," + y + ") es: " + resultado);
    }

    public static int pedirNumero(Scanner sc, String mensaje, int min, int max) {
        int numero;
        do {
            System.out.print(mensaje);
            while (!sc.hasNextInt()) {
                System.out.print("Eso no es un número. " + mensaje);
                sc.next();
            }
            numero = sc.nextInt();
            if (numero < min || numero > max) {
                System.out.println("Debe estar entre " + min + " y " + max);
            }
        } while (numero < min || numero > max);
        return numero;
    }
