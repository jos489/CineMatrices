import java.util.Scanner;

public class matriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Vuestra matriz de 4x5 (si la tenéis como int[][] con 0, cambiad 'L' por 0 y 'O' por 1)
        char[][] butacas = new char;
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                butacas[i][j] = 'L';
            }
        }

        // 1. Mostrar mapa de 4 filas y 5 columnas de forma ordenada
        System.out.println("=== MAPA DE BUTACAS ===");
        System.out.println("    0 1 2 3 4");
        for (int i = 0; i < butacas.length; i++) {
            System.out.print("F" + i + ": ");
            for (int j = 0; j < butacas[i].length; j++) {
                System.out.print(butacas[i][j] + " ");
            }
            System.out.println();
        }

        // 2. Pedir fila y columna por teclado y reservar si está en los límites
        System.out.print("\nIntroduce fila (0-3): ");
        int fila = sc.nextInt();
        System.out.print("Introduce columna (0-4): ");
        int columna = sc.nextInt();

        if (fila >= 0 && fila < butacas.length && columna >= 0 && columna < butacas.length) {
            butacas[fila][columna] = 'O'; // Ocupada
            System.out.println("Butaca reservada correctamente.");
        } else {
            System.out.println("Error: Coordenadas fuera de los límites.");
        }

        // Mostrar mapa actualizado
        System.out.println("\n=== MAPA ACTUALIZADO ===");
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                System.out.print(butacas[i][j] + " ");
            }
            System.out.println();
        }
        // 3. Contar butacas libres y ocupadas
        int libres = 0;
        int ocupadas = 0;

        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                if (butacas[i][j] == 'L') { // Si usáis números, cambiad 'L' por 0
                    libres++;
                } else {
                    ocupadas++;
                }
            }
        }

        System.out.println("\n=== RESUMEN DE LA SALA ===");
        System.out.println("Butacas ocupadas: " + ocupadas);
        System.out.println("Butacas libres: " + libres);


        sc.close();
    }
}


