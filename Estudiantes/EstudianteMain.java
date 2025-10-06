package Estudiantes;

public class EstudianteMain {
    public EstudianteMain() {
    }

    public static void main(String[] args) {
       //instanciando los objetos a crear

        Estudiante estudiante1 = new Estudiante("Juan",25,"Administracion",18);
        Estudiante estudiante2 = new Estudiante("Maria",25,"Administracion",18);
        Estudiante estudiante3 = new Estudiante("Brad",25,"Administracion",18);
        Estudiante estudiante4 = new Estudiante("Jessica",25,"Administracion",18);
        Estudiante estudiante5 = new Estudiante("Thalia",25,"Administracion",18);
        Estudiante estudiante6 = new Estudiante("Grecia",20,"Diseñadora",15);
        //estudiante1.nombre = "Juan";

        estudiante1.saludar();
        System.out.println("me llamo:"+ estudiante1.nombre);

        System.out.println("==============================");

        estudiante6.saludar();
        System.out.println("me llamo: "+ estudiante6.nombre);


    }


}
