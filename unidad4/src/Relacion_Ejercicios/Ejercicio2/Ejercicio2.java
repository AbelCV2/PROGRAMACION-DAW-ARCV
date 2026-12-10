package Relacion_Ejercicios.Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

    public static int[] ordenacionShell(int vector[]) {
                int cont=0;
                final int N=vector.length; 
                int k=N/2;
                   while (k>=1){ 
                     for (int i = 0; i < k; i++){
                       //para cada subvector recorremos sus elementos
                       for (int j = k+i; j < N; j+= k)
                       {
                         int v = vector[j];
                         int n = j - k;
                         while (n>=0&& vector[n] >v){
                           vector[n + k] = vector[n];
                           n-=k;
                         }
                         vector[n + k] = v;
                       } 
                     } 
                   //obtenemos un nuevo salto
                   k /= 2;
                   } 
                   return vector;
        }
    public static void main(String[] args) {
        
        int x;
        
        

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la cantidad de numeros que desea agregar:");
        x=sc.nextInt();

        int[] vector = new int[x];

        System.out.println();

        System.out.println("Ahora introduzca los numeros que desea guardar:");

        for (int i=0 ; i<vector.length ; i++) {
            vector[i]=sc.nextInt();
        }

        System.out.println();

        System.out.println("Los numeros guardados son:");

        for (int i=0 ; i<vector.length ; i++) {
            System.out.print(vector[i]+" ");
        }

        System.out.println();

        System.out.println("El arreglo de numeros es:");

        // APLICACION DEL ORDENAMIENTO -- USE EL DE SHELLSORT

        ordenacionShell(vector);

        for (int i=0 ; i<vector.length ; i++) {
            System.out.print(vector[i]+" ");
        }

    }
}
