package prog2tp3;

class Estudiantes {
    private String nombre;
    private String apellido;
    private int curso;
    private int calificacion;

    public void setEstudiante(String apellido, String nombre, int curso) {
        if (apellido != null && nombre != null && curso >0){
            this.apellido = apellido;
            this.nombre = nombre;
            this.curso = curso;
            this.calificacion = 0;
            System.out.println("Estudiante guardado correctamente.");
        } else {
            System.out.println("Ingrese los datos correctamente.");
        }
        
    }

    public String mostrarInfo() {  
        return "Apellido: " + apellido + "\nNombre: " + nombre + "\nCurso: " + curso + "\nCalificación: " + calificacion; 
    }
    
    public void subirCalificacion(int puntos) {
        calificacion += puntos;
        System.out.println("Calificación aumentada a: " + calificacion);
    }
    
    public void bajarCalificacion(int puntos) {
        calificacion -= puntos;
        System.out.println("Calificación disminuida a: " + calificacion);
    }
    
}
