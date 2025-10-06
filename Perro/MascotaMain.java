package Perro;

public class MascotaMain {
    public static void main(String[] args) {
        Mascota Mascota1 = new Mascota();
        Mascota1.nombre = "romina";
        Mascota1.raza = "schnauzer";
        Mascota1.color = "gris";

        Mascota Mascota2 = new Mascota();
        Mascota2.nombre = "lucas";
        Mascota2.raza = "gollden";
        Mascota2.color = "mostaza";

        Mascota Mascota3 = new Mascota();
        Mascota3.nombre = "tobi";
        Mascota3.raza = "doberman";
        Mascota3.color = "marron";

        System.out.println("la mascota :"+ Mascota1.nombre + " es de color " + Mascota1.color + " y de raza " + Mascota1.raza);
    }
}
