package Coche;

public class CocheMain {
    public static void main(String[] args) {
        Coche Coche1 = new Coche("toyota","negro");
        Coche Coche2 = new Coche("velorex","beige");
        Coche Coche3 = new Coche("volvo","gris");

        Coche1.arrancar();
        System.out.println("mi coche es de color:"+ Coche1.color +" y es de marca "+ Coche1.marca);
        System.out.println("=====================================================================");


        Coche2.corre();
        System.out.println("El coche :"+ Coche2.color +" y  de marca "+ Coche2.marca+ " corre bien");
    }

}
