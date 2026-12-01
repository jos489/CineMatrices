public class matriz {
    public static void main(String[] args) {

        char[][] butacas = new char[4][5];


        for (int fila = 0; fila < butacas.length; fila++) {
            for (int columna = 0; columna < butacas[fila].length; columna++) {
                butacas[fila][columna] = 'L';
            }
        }

        System.out.println("La sala está preparada.");
    }
}

