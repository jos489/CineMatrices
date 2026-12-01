import java.util.Scanner;

public class matriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inicializar la matriz 4x5 fuera del bucle para conservar las reservas
        char[][] butacas = new char[4][5];
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[i].length; j++) {
                butacas[i][j] = 'L';
            }
        }

        int opcion;

        do {
            System.out.println("\n=== MENÚ DEL CINE ===");
            System.out.println("1. Ver sala de cine.");
            System.out.println("2. Reservar una butaca.");
            System.out.println("3. Ver resumen de butacas libres/ocupadas y salir.");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    // Mostrar sala
                    System.out.println("\n=== PLANO DE LA SALA ===");
                    System.out.println("    0 1 2 3 4");
                    for (int i = 0; i < butacas.length; i++) {
                        System.out.print("F" + i + ": ");
                        for (int j = 0; j < butacas[i].length; j++) {
                            System.out.print(butacas[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                    // Reservar butaca
                    System.out.print("Introduce fila (0-3): ");
                    int fila = sc.nextInt();
                    System.out.print("Introduce columna (0-4): ");
                    int columna = sc.nextInt();

                    if (fila >= 0 && fila < butacas.length && columna >= 0 && columna < butacas[0].length) {
                        if (butacas[fila][columna] == 'L') {
                            butacas[fila][columna] = 'O';
                            System.out.println("Butaca reservada correctamente.");
                        } else {
                            System.out.println("Esa butaca ya está ocupada.");
                        }
                    } else {
                        System.out.println("Error: Coordenadas fuera de los límites.");
                    }
                    break;

                case 3:
                    // Contar butacas y salir
                    int libres = 0;
                    int ocupadas = 0;
                    for (int i = 0; i < butacas.length; i++) {
                        for (int j = 0; j < butacas[i].length; j++) {
                            if (butacas[i][j] == 'L') {
                                libres++;
                            } else {
                                ocupadas++;
                            }
                        }
                    }
                    System.out.println("\n=== RESUMEN DE LA SALA ===");
                    System.out.println("Butacas ocupadas: " + ocupadas);
                    System.out.println("Butacas libres: " + libres);
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }

        } while (opcion != 3);

        sc.close();
    }
}


