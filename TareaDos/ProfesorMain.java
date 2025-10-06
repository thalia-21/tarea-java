package TareaDos;

public class ProfesorMain {
    public static void main(String[] args) {
        Profesor Profesor1=new Profesor("belen","matematica",1200);
        Profesor Profesor2=new Profesor("julio","Redes",1500);
        Profesor Profesor3=new Profesor("teresa","comunicacion",1800);



        Profesor1.mostrarProfesor();
        Profesor1.aumentarSalario();

    }
}
