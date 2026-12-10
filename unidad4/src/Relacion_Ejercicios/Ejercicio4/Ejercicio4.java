package Relacion_Ejercicios.Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        int[] loteria = {24, 78, 17, 13, 9, 4};

        int[] usuario = new int[loteria.length];

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese sus numeros para le boleto:");

        for (int i=0 ; i<usuario.length ; i++){
            usuario[i]=sc.nextInt();

            if (usuario[i]<=0) {
                System.out.println("No pueden ir numeros negativos");
                return;
            }
        }


        System.out.println();
        
        System.out.println("Su boleto:");
        for (int i=0 ; i<usuario.length ; i++) {
            System.out.print(usuario[i]+" ");
        }

        System.out.println();

        System.out.println("Boleto ganador:");
        for (int i=0 ; i<loteria.length ; i++) {
            System.out.print(loteria[i]+" ");
        }

        // COMPROBAR LAS IGUALDADES

        int contador=0;

        // for (int i=0 ; i<loteria.length ; i++){
        //     for (int j=0 ; j<usuario.length ; j++){
        //         if (loteria[i]==usuario[j]) {
        //             contador++;
        //         }
        //     }
        // }


        for (int i=0 ; i<loteria.length ; i++) {
            if(loteria[i]==usuario[i]) {
                contador++;
            }
        }
        System.out.println();
        System.out.println("Han coincidido: "+contador+" numeros");
    }
}
