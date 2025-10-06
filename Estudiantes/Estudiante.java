package Estudiantes;

public class Estudiante {
    //creando los atributos
    String nombre;
    int edad;
    String carrera;
    int nota;

    public Estudiante() {
    }

    // constructor
    public Estudiante(String nombre, int edad, String carrera, int nota) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.nota = nota;
    }

    //creando los metodos de la clase
    void saludar(){
        System.out.println("hola , buenas tardes");
    }
    public void estudiar(String curso){
        System.out.println("Estoy estudiando: "+ curso);
    }
}
