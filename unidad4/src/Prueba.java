public class Prueba {
    public static void main(String[] args) {
        int[][] matriz = new int[3][3];

        for(int i=0 ; i<matriz.length ; i++) {
            for (int j=0 ; j<matriz[i].length ; j++) {
                matriz[i][j]=(int)(Math.random()*(10+1-1)-1);
            }
        }

        for(int i=0 ; i<matriz.length ; i++) {
            for (int j=0 ; j<matriz[i].length ; j++) {
                System.out.print(matriz[i][j]);
            }

            System.out.println();
        }

        System.out.println(matriz[0][0]);
        System.out.println(matriz[0][1]);
        System.out.println(matriz[0][2]);
        System.out.println();
        System.out.println(matriz[1][0]);
        System.out.println(matriz[1][1]);
        System.out.println(matriz[1][2]);
        System.out.println();
        System.out.println(matriz[2][0]);
        System.out.println(matriz[2][1]);
        System.out.println(matriz[2][2]);
    }
}
