public class Practica3 {
    public static void main(String[] args) {
        
        int[] vector1 = {1,2,3,4,5};

        int[] vector2 = new int[vector1.length-1];

        for (int i=0 ; i<vector1.length-1 ; i++) {
            vector2[i]=vector1[i];
        }

        for (int i=0 ; i<vector2.length ; i++) {
            System.out.print(vector2[i]+", ");
        }

        System.out.println();
    }
}
