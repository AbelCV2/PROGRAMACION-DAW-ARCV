package Proyecto1;

public class Main {
    public static void main(String[] args) {
        Batalla b1 = new Batalla();

        b1.CrearListaPersonaje();

        b1.MostrarListas();

        System.out.println();

        b1.IniciarBatalla();
    }
}
