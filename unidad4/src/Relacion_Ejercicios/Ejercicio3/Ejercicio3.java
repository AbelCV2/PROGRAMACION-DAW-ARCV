package Relacion_Ejercicios.Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        
        int x;

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la longitud del vector:");

        x=sc.nextInt();

        int[] vector = new int[x];


        System.out.println("Ahora introduzca los valores dentro del vector:");
        for (int i=0 ; i<vector.length ; i++) {
            vector[i]=sc.nextInt();
        }

        for (int i=0 ; i<vector.length ; i++) {
            System.out.print(vector[i]+" ");
        }

        int menor=vector[0];
        int mayor=vector[0];

        for (int i=0 ; i<vector.length ; i++) {
            if (vector[i]>mayor) {
                mayor=vector[i];
            }

            if (vector[i]<menor) {
                menor=vector[i];
            }

            // if (mayor<menor) {
            //     menor=mayor;
            // }

            
        }

        System.out.println();
        System.out.println("El mayor valor es: "+mayor);
        System.out.println("El menor valor es: "+menor);
    }
}
