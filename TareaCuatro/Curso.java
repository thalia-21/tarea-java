package TareaCuatro;

public class Curso {
    String nombre;
    int creditos;
    String horario;

    public Curso(String nombre, int creditos, String horario) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.horario = horario;
    }

    void mostrarCurso() {
        System.out.println("Curso: " + nombre + " con Créditos  " + creditos + " y Horario de " + horario);

    }
    void cambiarHorario(String nuevoHorario) {
        this.horario = nuevoHorario;
    }
    void agregarCredito(int cantidad) {

        creditos += cantidad;
    }

}
