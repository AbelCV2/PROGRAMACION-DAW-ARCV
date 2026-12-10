import java.util.Scanner;

public class Practica4 {
    
    public static void AgregarValor() {
        int[] vector1 = {1,2,3,4,5};

        int[] vector2 = new int[vector1.length];

        for (int i=0 ; i<vector2.length ; i++) {
            vector2[i]=vector1[i];
        }

        Scanner sc = new Scanner(System.in);

        int nuevo;

        System.out.println("En que posicion quieres agregar el nuevo numero? (0-4):");

        nuevo=sc.nextInt();

        System.out.println("Que numero desea agregar?");

        int numero;

        numero=sc.nextInt();

        if (nuevo>4 || nuevo<0) {
            nuevo=0;
            vector2[nuevo]=numero;
        }

        else {
            vector2[nuevo]=numero;
        }

        
        for (int i=0 ; i<vector2.length ; i++) {
            System.out.print(vector2[i]+", ");
        }

        System.out.println();

    }
    
    public static void main(String[] args) {
        AgregarValor();
    }
}
