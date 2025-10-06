package TareaTres;

public class Pelota {
    String tipo;
    String color;
    int precio;


    public Pelota(String tipo, String color, int precio) {
        this.tipo = tipo;
        this.color = color;
        this.precio = precio;
    }

    void mostrarInfo(){
        System.out.println("la pelota es de "+ tipo + " y de color "+color+ " con precio de "+ precio);
    }
    void peso(){
        System.out.println("la pelota pesa:");

    }
    void diseño(){
        System.out.println("es de diseño femenino");
    }
}
