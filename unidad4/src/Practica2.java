import java.util.Scanner;

public class Practica2 {
    public static void main(String[] args) {
        
        int[] vector1 = {2,3,5,7,8,2};

        int[] vector2 = new int[(vector1.length)+1];

        for (int i=0 ; i<vector1.length ; i++) {
            vector2[i]=vector1[i];
        }

        Scanner sc = new Scanner(System.in);

        int extra1;

        System.out.println("Ingrese el valor extra:");
        
        extra1=sc.nextInt();

        vector2[vector2.length-1]=extra1;


        for (int i=0 ; i<vector2.length ; i++) {
            System.out.print(vector2[i]+", ");
        }

        System.out.println();
    }
}
