package TareaUno;

public class Alumno {

    String nombre;
    int edad;
    String grado;

    public Alumno(String nombre, int edad, String grado) {
        this.nombre = nombre;
        this.edad = edad;
        this.grado = grado;
    }
    void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " de " + edad + " años y esta en " + grado+" grado de secundaria");
    }

    void cambiarGrado() {
        System.out.println("pasa al siguiente grado");
    }

    void cumplirAnios() {
        edad++;
    }
}
