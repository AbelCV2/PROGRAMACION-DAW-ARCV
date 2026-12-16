package Relacion_Ejercicios.Ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese el numero de filas que usara para sus matrices:");

        int x;

        x=sc.nextInt();


        int[][] matriz1 = new int[x][3];
        int[][] matriz2 = new int[x][3];

        int[][] matriz3 = new int[x][3];

        //DARLES VALORES ALEATORIOS A MIS MATRICES

        for(int i=0 ; i<matriz1.length ; i++) {
            for (int j=0 ; j<matriz1[i].length ; j++) {
                matriz1[i][j]=(int)(Math.random()*(10+1-1)+1);
            }
        }

        for(int i=0 ; i<matriz2.length ; i++) {
            for (int j=0 ; j<matriz2[i].length ; j++) {
                matriz2[i][j]=(int)(Math.random()*(10+1-1)+1);
            }
        }
        System.out.println();
        for(int i=0 ; i<matriz1.length ; i++) {
            for (int j=0 ; j<matriz1[i].length ; j++) {
                System.out.print(matriz1[i][j]+" ");
            }

            System.out.println();
        }

        System.out.println();


        for(int i=0 ; i<matriz2.length ; i++) {
            for (int j=0 ; j<matriz2[i].length ; j++) {
                System.out.print(matriz2[i][j]+" ");
            }

            System.out.println();
        }

        // OPERACIONES PARA LA TERCERA MATRIZ (SUMA, PRODUCTO, MEDIA)

        //SUMA

        // int suma;

        // for(int i=0 ; i<matriz1[0].length ; i++){
        //     for (int j=0 ; j<matriz2[0].length ; j++) { //ESTA MAL HECHO, AUN FALTA
        //         for (int k=0 ; k<matriz3[0].length ; k++) {
        //             matriz3[0][k]=matriz1[0][i]+matriz2[0][j];
        //         } 
        //     }
        // }

        for (int i=0 ; i<matriz3.length ; i++) {

            //SUMA
            matriz3[i][0]=matriz1[i][0]+matriz2[i][0];

            // PRODUCTO
            matriz3[i][1]=matriz1[i][1]*matriz2[i][1];

            // MEDIA ENTERO
            matriz3[i][2]=(matriz1[i][2]+matriz2[i][2])/2;
        }


        // IMPRIMIR EL VECTOR 3 (CON TODAS LAS OPERACIONES YA HECHAS) --> FINAL 
        System.out.println();
        for (int i=0 ; i<matriz3.length ; i++) {
            for (int j=0 ; j<matriz3[i].length ; j++) {
                System.out.print(matriz3[i][j]+" ");
            }
            System.out.println();
        }
    }
}
