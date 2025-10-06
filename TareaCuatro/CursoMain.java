package TareaCuatro;

public class CursoMain {
    public static void main(String[] args) {
        Curso Curso1=new Curso("ingles",5,"lunes");
        Curso Curso2=new Curso("historia",5,"miercoles");
        Curso Curso3=new Curso("ciencias",5,"lunes");


        Curso1.mostrarCurso();
        System.out.println("Curso: " +Curso1.nombre + " con Créditos  " + Curso1.creditos + " y Horario de " + Curso1.horario);
        Curso2.mostrarCurso();

    }
}
