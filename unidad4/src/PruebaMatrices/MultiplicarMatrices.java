package PruebaMatrices;

public class MultiplicarMatrices {
    int[][] matriz1;
    int[][] matriz2;
    int[][] matriz3;
    
    public MultiplicarMatrices () {}

    public MultiplicarMatrices (int[][] matriz1 , int[][] matriz2) {
        this.matriz1=matriz1;
        this.matriz2=matriz2;
    }

    public int[][] getMatriz1() {
        return matriz1;
    }

    public void setMatriz1(int[][] matriz1) {
        this.matriz1 = matriz1;
    }

    public int[][] getMatriz2() {
        return matriz2;
    }

    public void setMatriz2(int[][] matriz2) {
        this.matriz2 = matriz2;
    }

    public void setMatriz3(int[][] matriz3) {
        this.matriz3=matriz3;
    }

    public int[][] getMatriz3() {
        return matriz3;
    }
    
    public void Multiplicar(int[][] matriz1 , int[][] matriz2) {
        for (int i = 0; i < matriz1.length; i++) {//Recorrer las filas de A
            for (int j = 0; j < matriz2[i].length; j++) {//Recorrer las columnas de B
                for (int k = 0; k < matriz1[i].length; k++) {//Recorrer las filas de A
                    matriz3[i][j] += matriz1[i][k] * matriz2[k][j];

                    System.out.print(matriz3[i][j]+" | ");
                 }
             }
        }

    }

    public static void main(String[] args) {
        
        int[][] a={{1,2},{3,1}};
        int[][] b={{0,1},{2,1},{3,4}};
        int[][] c={{0,0,0},{0,0,0}};
        

        

        MultiplicarMatrices multi1 = new MultiplicarMatrices(a, b);

        multi1.setMatriz3(c);

        multi1.Multiplicar(a, b);

    }
}
