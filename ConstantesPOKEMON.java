import java.util.Scanner;

public class ConstantesPOKEMON {
     
    /*Tipos actuales de pokemon*/
    public static String[] tiposPokemon = {
		"ACERO", 
		"AGUA", 
		"BICHO",
		"DRAGÓN",
		"ELÉCTRICO",
		"FANTASMA",
		"FUEGO",
		"HADA",
		"HIELO",
		"LUCHA",
		"NORMAL",
		"PLANTA",
		"PSÍQUICO",
		"ROCA",
		"SINIESTRO",
		"TIERRA",
		"VENENO",
		"VOLADOR"
	};
     
    /*Mensaje segun la eficacia*/
    public static String[] MENSAJES_EFICACIAS = {
		"NO ES MUY EFICAZ", 
		"NEUTRO", 
		"ES MUY EFICAZ", 
		"NO AFECTA",
		"DOBLEMENTE EFICAZ", 
		"DOBLEMENTE NO MUY EFICAZ"
	};
  
    /*INDICES de los mensaje anteriores
        Asi no debes recordar en que posicion esta cada uno
    */
     
    public static int INDICE_NME=0;
    public static int INDICE_NEUTRO=1;
    public static int INDICE_EME=2;
    public static int INDICE_NA=3;
    public static int INDICE_DE=4;
    public static int INDICE_DNE=5;
     
    /*Eficiacias*/
    public static double EFICACIA_DE=4;          // DOBLEMENTE EFICAZ
    public static double EFICACIA_EME=2;        //  ES MUY EFICAZ
    public static double EFICACIA_NEUTRO=1;    //   ES NEUTRO
    public static double EFICACIA_NME=0.5;    //    ES MUY EFICAZ
    public static double EFICACIA_DNE=0.25;  //     DOBLEMENTE NO ES EFICAZ
    public static double EFICACIA_NA=0;     //      NO AFECTA

    /*
        FILAS = Pokemon atacante
        COLUMNAS = Pokemon que recibe el ataque
         
        Significados de los números:
            - 0.5: el atacante hace la mitad de daño al oponente (No es muy eficaz) 
            - 1: el atacante hace un daño neutro al oponente (No se da información pero diremos neutro)
            - 2: el atacante hace el doble de daño al oponente (Es muy eficaz)
            - 0: el atacante hace un daño nulo al oponente (No afecta)
    */
	
    public static double[][] efectividadesPokemon = {
		
        /*ACERO   AGUA   BICHO   DRAGON   ELÉC   FANT   FUEGO   HADA   HIELO   LUCHA   NORMAL   PLANTA   PSI   ROCA   SINIE  TIERRA   VENENO   VOLADOR   */
        { 0.5   , 0.5  ,   1   ,   1    , 0.5  ,  1   ,  0.5   ,  2  ,   2   ,   1   ,    1    ,   1   ,  1   ,  2  ,   1   ,   1   ,    1   ,   1  },//----ACERO
        {  1    , 0.5  ,   1   ,  0.5   ,  1   ,  1   ,   2    ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  2  ,   1   ,   2   ,    1   ,   1  },//----AGUA
        { 0.5   ,  1   ,   1   ,   1    ,  1   , 0.5  ,  0.5   , 0.5 ,   1   ,  0.5  ,    1    ,   2   ,  2   ,  1  ,   2   ,   1   ,   0.5  ,  0.5 },//----BICHO
        { 0.5   ,  1   ,   1   ,   2    ,  1   ,  1   ,   1    ,  0  ,   1   ,   1   ,    1    ,   1   ,  1   ,  1  ,   1   ,   1   ,    1   ,   1  },//----DRAGÓN
        {  1    ,  2   ,   1   ,  0.5   , 0.5  ,  1   ,   1    ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  1  ,   1   ,   0   ,    1   ,   2  },//----ELÉCTRICO
        {  1    ,  1   ,   1   ,   1    ,  1   ,  2   ,   1    ,  1  ,   1   ,   1   ,    0    ,   1   ,  2   ,  1  ,  0.5  ,   1   ,    1   ,   1  },//----FANTASMA
        {  2    , 0.5  ,   2   ,  0.5   ,  1   ,  1   ,  0.5   ,  1  ,   2   ,   1   ,    1    ,   2   ,  1   , 0.5 ,   1   ,   1   ,    1   ,   1  },//----FUEGO
        { 0.5   ,  1   ,   1   ,   2    ,  1   ,  1   ,  0.5   ,  1  ,   1   ,   2   ,    1    ,   1   ,  1   ,  1  ,   2   ,   1   ,   0.5  ,   1  },//----HADA
        { 0.5   , 0.5  ,   1   ,   2    ,  1   ,  1   ,  0.5   ,  1  ,  0.5  ,   1   ,    1    ,   2   ,  1   ,  1  ,   1   ,   2   ,    1   ,   2  },//----HIELO
        {  2    ,  1   ,  0.5  ,   1    ,  1   ,  0   ,   1    , 0.5 ,   2   ,   1   ,    2    ,   1   , 0.5  ,  2  ,   2   ,   1   ,   0.5  ,  0.5 },//----LUCHA
        { 0.5   ,  1   ,   1   ,   1    ,  1   ,  0   ,   1    ,  1  ,   1   ,   1   ,    1    ,   1   ,  1   , 0.5 ,   1   ,   1   ,    1   ,   1  },//----NORMAL
        { 0.5   ,  2   ,  0.5  ,  0.5   ,  1   ,  1   ,  0.5   ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  2  ,   1   ,   2   ,   0.5  ,  0.5 },//----PLANTA
        { 0.5   ,  1   ,   1   ,   1    ,  1   ,  1   ,   1    ,  1  ,   1   ,   2   ,    1    ,   1   , 0.5  ,  1  ,   0   ,   1   ,    2   ,   1  },//----PSÍQUICO
        { 0.5   ,  1   ,   2   ,   1    ,  1   ,  1   ,   2    ,  1  ,   2   ,  0.5  ,    1    ,   1   ,  1   ,  1  ,   1   ,  0.5  ,    1   ,   2  },//----ROCA
        {  1    ,  1   ,   1   ,   1    ,  1   ,  2   ,   1    , 0.5 ,   1   ,  0.5  ,    1    ,   1   ,  2   ,  1  ,  0.5  ,   1   ,    1   ,   1  },//----SINIESTRO
        {  2    ,  1   ,  0.5  ,   1    ,  2   ,  1   ,   2    ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  2  ,   1   ,   1   ,    2   ,   0  },//----TIERRA
        {  0    ,  1   ,   1   ,   1    ,  1   , 0.5  ,   1    ,  2  ,   1   ,   1   ,    1    ,   2   ,  1   , 0.5 ,   1   ,  0.5  ,   0.5  ,   1  },//----VENENO
        { 0.5   ,  1   ,   2   ,   1    , 0.5  ,  1   ,   1    ,  1  ,   1   ,   2   ,    1    ,   2   ,  1   , 0.5 ,   1   ,   1   ,    1   ,   1  }//-----VOLADOR
    };

	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do while (opcion != 0){
            System.out.println("\n\n\n===== TABLA DE TIPOS POKEMON =====");
            System.out.println("1. Mostrar debilidades");
            System.out.println("2. Mostrar los tipos a los que un tipo es muy eficaz");
            System.out.println("3. Mostrar el daño de un tipo contra todos los tipos");
            System.out.println("4. Mostrar la información de un ataque contra un oponente");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    mostrarDebilidades(sc);
                    break;
                case 2:
                    mostrarTiposEficaces(sc);
                    break;
                case 3:
                    mostrarDanoContraTodos(sc);
                    break;
                case 4:
                    mostrarInformacionTipo(sc);
                    break;
                case 0:
                    System.out.println("Gracias por jugar, HASTA LUEGO!");
                    break;
                default:
                    System.out.println("Vaya... eso no estaba en el menú, ánimo campeón, inténtalo de nuevo ;)");
            }
        };
        sc.close();
    }

    public static void mostrarTipos() {
        for (int i = 0; i < tiposPokemon.length; i++) {
            System.out.print((i + 1) + "." + tiposPokemon[i] + "\n");
        }
        System.out.println();
    }

    public static int pedirTipo(Scanner sc) {
        int numero;
        mostrarTipos();
        do {
            System.out.print("Elige un tipo (1-" + tiposPokemon.length + "): ");
            numero = sc.nextInt();
        } while (numero < 1 || numero > tiposPokemon.length);
        return numero - 1;
    }

    public static int pedirUnoODos(Scanner sc) {
        int cuantos;
        do while (cuantos != 1 && cuantos != 2) {
            System.out.print("El pokemon es de 1 o de 2 tipos? : ");
            cuantos = sc.nextInt();
        };
        return cuantos;
    }

    public static String obtenerMensaje(double eficacia) {
        String mensaje;
        if (eficacia == EFICACIA_NA) {
            mensaje = MENSAJES_EFICACIAS[INDICE_NA];
        } else if (eficacia == EFICACIA_DNE) {
            mensaje = MENSAJES_EFICACIAS[INDICE_DNE];
        } else if (eficacia == EFICACIA_NME) {
            mensaje = MENSAJES_EFICACIAS[INDICE_NME];
        } else if (eficacia == EFICACIA_NEUTRO) {
            mensaje = MENSAJES_EFICACIAS[INDICE_NEUTRO];
        } else if (eficacia == EFICACIA_EME) {
            mensaje = MENSAJES_EFICACIAS[INDICE_EME];
        } else {
            mensaje = MENSAJES_EFICACIAS[INDICE_DE];
        }
        return mensaje;
    }

    
    public static void mostrarDebilidades(Scanner sc) {
        int cuantos = pedirUnoODos(sc);
        int tipo1 = pedirTipo(sc);
        int tipo2 = -1;
        if (cuantos == 2) {
            tipo2 = pedirTipo(sc);
        }

        System.out.println("Debilidades:");
        for (int atacante = 0; atacante < tiposPokemon.length; atacante++) {
            double multiplicador = efectividadesPokemon[atacante][tipo1];
            if (cuantos == 2) {
                multiplicador = multiplicador * efectividadesPokemon[atacante][tipo2];
            }

            if (multiplicador > EFICACIA_NEUTRO) {
                if (cuantos == 1) {
                    System.out.println("- " + tiposPokemon[atacante]);
                } else {
                    System.out.println("- " + tiposPokemon[atacante] + " : x" + (int) multiplicador);
                }
            }
        }
    }

    public static void mostrarTiposEficaces(Scanner sc) {
        int atacante = pedirTipo(sc);

        System.out.println(tiposPokemon[atacante] + " es muy eficaz contra:");
        for (int oponente = 0; oponente < tiposPokemon.length; oponente++) {
            if (efectividadesPokemon[atacante][oponente] == EFICACIA_EME) {
                System.out.println("- " + tiposPokemon[oponente]);
            }
        }
    }

    public static void mostrarDanoContraTodos(Scanner sc) {
        int atacante = pedirTipo(sc);

        System.out.println("Dano de " + tiposPokemon[atacante] + ":");
        for (int oponente = 0; oponente < tiposPokemon.length; oponente++) {
            double eficacia = efectividadesPokemon[atacante][oponente];
            System.out.println("- " + tiposPokemon[oponente] + " : " + obtenerMensaje(eficacia));
        }
    }

    public static void mostrarInformacionTipo(Scanner sc) {
        System.out.println("Tipo del ATACANTE:");
        int atacante = pedirTipo(sc);

        System.out.println("El OPONENTE:");
        int cuantos = pedirUnoODos(sc);
        int oponente1 = pedirTipo(sc);

        double eficacia = efectividadesPokemon[atacante][oponente1];
        if (cuantos == 2) {
            int oponente2 = pedirTipo(sc);
            eficacia = eficacia * efectividadesPokemon[atacante][oponente2];
        }

        System.out.println(obtenerMensaje(eficacia));
    }
}