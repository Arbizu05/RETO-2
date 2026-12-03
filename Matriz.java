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

    public static void rellenarMatriz(int[][] matriz) {
        Random random = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = random.nextInt(10);
            }
        }
    }

    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean posicionValida(int[][] matriz, int fila, int col) {
        return fila >= 0 && fila < matriz.length && col >= 0 && col < matriz.length;
    }

   
    public static int[] analizarVecinos(int[][] matriz, int x, int y) {
        int valor = matriz[y][x];
        int max = -1;
        int min = 10;
        int suma = 0;
        int cantidad = 0;
        int iguales = 0;

        for (int fila = y - 1; fila <= y + 1; fila++) {
            for (int col = x - 1; col <= x + 1; col++) {
                boolean esElMismo = (fila == y && col == x);
                if (!esElMismo && posicionValida(matriz, fila, col)) {
                    int vecino = matriz[fila][col];
                    if (vecino > max) {
                        max = vecino;
                    }
                    if (vecino < min) {
                        min = vecino;
                    }
                    if (vecino == valor) {
                        iguales++;
                    }
                    suma += vecino;
                    cantidad++;
                }
            }
        }
        return new int[] { max, min, suma, cantidad, iguales };
    }

    public static String clasificar(int[][] matriz, int x, int y) {
        int valor = matriz[y][x];
        int[] datos = analizarVecinos(matriz, x, y);
        int max = datos[0];
        int min = datos[1];
        int suma = datos[2];
        int cantidad = datos[3];
        int iguales = datos[4];

        if (cantidad == 0) {
            return "NINGUNO"; 
        }

        long mediaRedondeada = Math.round((double) suma / cantidad);

        if (valor > max) {
            return "PICO";
        } else if (valor < min) {
            return "VALLE";
        } else if (valor == mediaRedondeada || iguales >= 3) {
            return "MESETA";
        } else {
            return "NINGUNO";
        }
    }
}
