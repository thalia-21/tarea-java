package ClasePersona;

public class personaMain {
    public static void main(String[] args) {
        persona Persona1 = new persona();
        Persona1.nombre = "juan";
        Persona1.edad = 25;
        Persona1.profesion = "ingeniero";

        persona Persona2 = new persona();
        Persona2.nombre = "pedro";
        Persona2.edad = 30;
        Persona2.profesion = "medico";

        persona Persona3 = new persona();
        Persona3.nombre = "felipe";
        Persona3.edad = 28;
        Persona3.profesion = "mecanico";

        System.out.println("hola,me llamo :"+ Persona2.nombre + " soy " + Persona2.profesion) ;

    }
}
