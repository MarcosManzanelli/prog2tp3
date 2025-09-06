package prog2tp3;

public class registroEstudiantes {

    public static void main(String[] args) {
        Estudiantes a = new Estudiantes();
        a.setEstudiante("Manzanelli", "Marcos", 1);
        
        System.out.println(a.mostrarInfo());
        
        a.subirCalificacion(7);
        a.bajarCalificacion(3);
        
        System.out.println(a.mostrarInfo());
    }

}
