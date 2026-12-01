package ArraysDinamicos;

import java.util.Scanner;

public class ActividadI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad;

        System.out.println("Introduzca cuantos nombres quiere almacenar:");

        cantidad=sc.nextInt()+1;
        
        String nombre;

        String[] nombres = new String[cantidad];

        System.out.println("Introduce el nombre:");
        


        for (int i=0 ; i<nombres.length ; i++) {
            
            nombre=sc.nextLine();
            nombres[i]=nombre;

            // for (int j=0 ; j<nombres.length ; j++) {
            //     System.out.print(nombres[j]+", ");
            // }

        }

        System.out.println();

        System.out.println("Primer nombre: "+nombres[(cantidad+1)-cantidad]);

        System.out.println();

        System.out.println("Ultimo nombre: "+nombres[cantidad-1]);
        
        System.out.println();
        
        
        // MOSTRAR TODOS LOS NOMBRES
        
        for (int i=0 ; i<nombres.length ; i++) {
            System.out.print(nombres[i]+" | ");
        }




        


    }
}
