import java.util.Scanner;

public class Practica5 {
    
    public static void AgregarValorD() {
        int[] vector1 = {1,2,3,4,5};

        int[] vector2 = new int[vector1.length+1];

        Scanner sc = new Scanner(System.in);

        int posicion;

        int numero;

        for (int i=0 ; i<vector2.length ; i++) {
            vector2[i]=vector1[i];
        }

        System.out.println("En que posicion desea agregar el numero?");

        posicion=sc.nextInt();

        // System.out.println("Que numero desea agregar?");

        numero=12;
        
        // if(posicion>vector2.length) {
        //     posicion=0;
        //     vector2[posicion]=numero;
        // }

        // else {
        //     vector2[posicion]=numero;
        // }

        for (int i=0 ; i<vector2.length ; i++) {
            vector2[i]=vector2[vector2.length-1];
        }

        for(int i=0 ; i<vector2.length ; i++) {
            System.out.print(vector2[i]+", ");
        }
    }
    
    public static void main(String[] args) {
        AgregarValorD();
    }
}
