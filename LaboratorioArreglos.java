package laboratorioarreglos;

import java.util.Random;
import java.util.Scanner;

public class LaboratorioArreglos {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("====== MENU PRINCIPAL ======");
            System.out.println("1. Arreglo unidimensional");
            System.out.println("2. Estadisticas de un arreglo");
            System.out.println("3. Matriz bidimensional");
            System.out.println("4. Suma de matrices");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    arregloUnidimensional(entrada);
                    break;
                case 2:
                    operacionesArreglo();
                    break;
                case 3:
                    matrizBidimensional(entrada);
                    break;
                case 4:
                    sumarMatrices(entrada);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        } while (opcion != 5);

        entrada.close();
    }

    // Ejercicio 1
    public static void arregloUnidimensional(Scanner entrada) {
        int[] numeros = new int[5];

        System.out.println("Ingrese 5 numeros enteros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("\nValores ingresados:");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
        System.out.println("\n");
    }

    // Ejercicio 2: Estadísticas en un arreglo
    public static void operacionesArreglo() {
        Random numeroAleatorio = new Random();
        int[] datos = new int[10];

        // Llenar arreglo con valores aleatorios
        for (int i = 0; i < datos.length; i++) {
            datos[i] = numeroAleatorio.nextInt(100) + 1; // entre 1 y 100
        }

        // Mostrar valores
        System.out.println("Arreglo generado:");
        for (int dato : datos) {
            System.out.print(dato + " ");
        }
        System.out.println();

        // Calcular máximo, mínimo y promedio
        int maximo = datos[0], minimo = datos[0], suma = 0;
        for (int dato : datos) {
            if (dato > maximo) {
                maximo = dato;
            }
            if (dato < minimo) {
                minimo = dato;
            }
            suma += dato;
        }

        double promedio = (double) suma / datos.length;
        System.out.println("Mayor: " + maximo);
        System.out.println("Menor: " + minimo);
        System.out.println("Promedio: " + promedio + "\n");
    }

    // Ejercicio 3: Matriz 3x3
    public static void matrizBidimensional(Scanner entrada) {
        int[][] matriz = new int[3][3];

        System.out.println("Ingrese valores para una matriz 3x3:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();
            }
        }

        System.out.println("\nMatriz ingresada:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    // Ejercicio 4: Suma de dos matrices 2x2
    public static void sumarMatrices(Scanner entrada) {
        int[][] matrizA = new int[2][2];
        int[][] matrizB = new int[2][2];
        int[][] resultado = new int[2][2];

        System.out.println("Ingrese valores para la matriz A:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                matrizA[i][j] = entrada.nextInt();
            }
        }

        System.out.println("Ingrese valores para la matriz B:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                matrizB[i][j] = entrada.nextInt();
            }
        }

        // Sumar matrices
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                resultado[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }

        System.out.println("\nResultado de la suma:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(resultado[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
}

