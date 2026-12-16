import java.util.Scanner;

public class OchoReinas {
    public static boolean esSeguro(int[][] tablero, int fila, int col) {

        // COMPROBAR LA COLUMNA

        for (int i=0 ; i<fila ; i++) {
            if (tablero[i][col]==1) {
                return false;
            }
        }

        // REVISAR DIAGONAL SUPERIOR IZQ

        int i=fila-1;
        int j=col-1;

        while (i>=0 && j>=0) {

            if (tablero[i][j]==1) {
                return false;
            }

            i--;
            j--;
        }

        // REVISAR DIAGONAL SUPERIOR DRCH

        i = fila-1;
        j = col+1;

        while (i>=0 && j<8) {

            if (tablero[i][j]==1) {
                return false;
            }

            i--;
            j++;
        }

        return true;
    }
    
    // METODO RECURSIVO PARA COLOCAR LAS REINAS

    public static boolean resolver(int[][] tablero, int fila) {

        // CASO BASE
        if (fila==8) {
            return true;
        }

        for (int columna=0 ; columna<8 ; columna++) {

            if (esSeguro(tablero, fila, columna)) {

                tablero[fila][columna]=1;

                // CASO RECURSIVO
                if (resolver(tablero, fila+1)) {
                    return true;
                }

                // BACKTRACKING
                tablero[fila][columna]=0;
            }
        }

        return false;
    }

    // METODO PARA COMPROBAR SI UNA POSICION ES SEGURA

    

    // METODO PARA IMPRIMIR EL TABLERO

    public static void imprimirTablero(int[][] tablero) {

        for (int i=0 ; i<tablero.length ; i++) {
            for (int j=0 ; j<tablero[i].length ; j++) {

                System.out.print(tablero[i][j]+" ");

            }

            System.out.println();
        }
    }

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] tablero = new int[8][8];

        System.out.println("Ingrese la columna de la primera reina (0-7):");

        int primeraColumna=sc.nextInt();

        //  AQUI AÑADI EL CONDICIONAL POR SI EL USUARIO METE UN NUMERO MAYOR A 7 O NEGATIVO

        if (primeraColumna>7 || primeraColumna<0) {
            System.out.println("Numero incorrecto. Ejecute de nuevo");
        }

        else {
            
            tablero[0][primeraColumna]=1;

            if (resolver(tablero, 1)) {
                imprimirTablero(tablero);
            } 
        
            else {
                System.out.println("No hay solucion con la reina en esa columna");
            }
        }
    }

    
}