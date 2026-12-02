package Examen_Unidad3.Ejercicio1;

public class Poliza {
    
    //ATRIBUTOS

    String cod_poliza, precio, caracteristicas;

    public Poliza() {}

    public Poliza(String cod_poliza, String precio, String caracteristicas) {
        this.cod_poliza=cod_poliza;
        this.precio=precio;
        this.caracteristicas=caracteristicas;
    }

    public String getCod_poliza() {
        return cod_poliza;
    }

    public void setCod_poliza(String cod_poliza) {
        this.cod_poliza = cod_poliza;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    public Poliza(Poliza otra) {
        this.cod_poliza=otra.getCod_poliza();
        this.precio=otra.getPrecio();
        this.caracteristicas=otra.getCaracteristicas();
    }

    public void ImprimirPoliza() {
        System.out.println("Codigo: "+getCod_poliza());
        System.out.println("Precio: "+getPrecio());
        System.out.println("Caracteristicas: "+getCaracteristicas());
    }
}
