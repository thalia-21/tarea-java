package CasaEjemplo;

public class CasaMain {
    public static void main(String[] args) {
        Casa miCasa1 = new Casa();
        miCasa1.puerta = 2;
        miCasa1.ventana = 4;
        miCasa1.area = 10;

        Casa miCasa2 = new Casa();
        miCasa2.puerta = 5;
        miCasa2.ventana = 3;
        miCasa2.area = 15;
        miCasa2.calcularArea();

        System.out.println("mi casa tiene:"+ miCasa2.ventana + " vetanas");
        System.out.println("el area de la casa es :"+ miCasa2.calcularArea());
    }
}
