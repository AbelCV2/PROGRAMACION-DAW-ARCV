public class Laberinto {
    int pos1=0;
    int pos2=0;
    char[][] laberinto;
    char[][] solucion;

    public static boolean esSeguro(int pos1, int pos2, char[][] laberinto, char[][] solucion) {
        return (pos1>=0 && pos1<laberinto.length) && (pos2>=0 && pos2<laberinto[pos1].length)
                && (laberinto[pos1][pos2]=='0') && (solucion[pos1][pos2]=='0');

    }

    public static boolean resolverDesde(int pos1, int pos2, char[][] laberinto, char[][] solucion) {
        if (pos1==laberinto.length-1 && pos2==laberinto[pos1].length-1) {
            solucion[pos1][pos2] = '1';
            return true;
        }

            if (esSeguro(pos1, pos2, laberinto, solucion)) {
                solucion[pos1][pos2] = '1';
            

            if (resolverDesde(pos1+1, pos2, laberinto, solucion)==true) {
                return true;
            }

            if (resolverDesde(pos1, pos2+1, laberinto, solucion)==true) {
                return true;
            }

            if (resolverDesde(pos1-1, pos2, laberinto, solucion)==true) {
                return true;
            }

            if (resolverDesde(pos1, pos2-1, laberinto, solucion)==true) {
                return true;
            }

            solucion[pos1][pos2] = '0';
            return false;
            }
        return false;
    }

    public static void main(String[] args) {
        char[][] laberinto = {
            {'0', '0', '#', '0'},
            {'#', '0', '#', '0'},
            {'#', '0', '0', '0'},
            {'#', '#', '0', '0'}
        };

        char[][] solucion = {
            {'0', '0', '0', '0'},
            {'0', '0', '0', '0'},
            {'0', '0', '0', '0'},
            {'0', '0', '0', '0'}
        };

        if (resolverDesde(0,0,laberinto,solucion) == true) {
            for (int i=0 ; i<solucion.length ; i++) {
                for (int j=0 ; j<solucion[i].length ; j++) {
                    System.out.print(solucion[i][j]+" ");
                }
                System.out.println();
            }
        }

        else {
            System.out.println("NO EXISTE CAMINO");
        }
    }
}
