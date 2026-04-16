package sistemanxn;

import java.util.Scanner;

public class Sistemanxn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el tamanio del sistema (n): ");
        int n = sc.nextInt();

        double[][] matriz = new double[n][n + 1];
        double[][] original = new double[n][n + 1];

        
        System.out.println("Ingresa la matriz aumentada:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n + 1; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
                original[i][j] = matriz[i][j];
            }
        }

        
        for (int i = 0; i < n; i++) {

            
            if (matriz[i][i] == 0) {
                boolean cambio = false;

                for (int k = i + 1; k < n; k++) {
                    if (matriz[k][i] != 0) {
                        double[] temp = matriz[i];
                        matriz[i] = matriz[k];
                        matriz[k] = temp;
                        cambio = true;
                        break;
                    }
                }

                if (!cambio) {
                    System.out.println("El sistema no tiene solución única.");
                    return;
                }
            }

            double pivote = matriz[i][i];

         
            for (int j = 0; j < n + 1; j++) {
                matriz[i][j] /= pivote;
            }

            
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = matriz[k][i];
                    for (int j = 0; j < n + 1; j++) {
                        matriz[k][j] -= factor * matriz[i][j];
                    }
                }
            }
        }

        
        System.out.println("\nMatriz");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n + 1; j++) {
                System.out.print(original[i][j] + "\t");
            }
            System.out.println();
        }

        
        System.out.println("\nSolucion:");
        for (int i = 0; i < n; i++) {
            System.out.println("x" + (i + 1) + " = " + matriz[i][n]);
        }

        sc.close();
    }
}

