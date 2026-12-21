public class Main {
    public static void main(String[] args) {
        // Instanciar (crear) un objeto de la clase Estudiante
        Estudiante e1 = new Estudiante();

        // Asignar valores a sus atributos
        e1.nombre = "Ana";
        e1.edad = 20;

        // Llamar a un metodo del objeto
        e1.mostrarInformacion();

        // Objeto con mis datos
        Estudiante e2 = new Estudiante();
        e2.nombre = "Santiago Sanchez";
        e2.edad = 20;
        e2.carrera = "Tecnologias de la Informacion";
        e2.mostrarInformacion();
    }
}
