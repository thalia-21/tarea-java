package TareaDos;

public class Profesor {
    String nombre;
    String especialidad;
    double salario;

    public Profesor(String nombre, String especialidad, double salario) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.salario = salario;
    }

    void mostrarProfesor() {
        System.out.println("Profesor: " + nombre + " de Especialidad: " + especialidad + " y su Salario es" + salario);
    }
    void aumentarSalario(double porcentaje) {
        System.out.println(salario += salario * porcentaje / 100);
    }
    void dictarClase(String curso) {
        System.out.println(nombre + " está dictando la clase de " + curso);
    }

}
