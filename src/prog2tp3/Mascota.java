package prog2tp3;

public class Mascota {
    private String nombre;
    private String especie;
    private int edad;
    
    public void setMascota(String nombre, String especie, int edad) {
        if (nombre != null && especie != null && edad >0){
            this.nombre = nombre;
            this.especie = especie;
            this.edad = edad;
            System.out.println("Mascota guardada correctamente.");
        } else {
            System.out.println("Ingrese los datos correctamente.");
        }
    }    
    public String mostrarInfo() {
        return "Nombre: " + nombre + "\nEspecie: " + especie + "\nEdad: " + edad; 
        }
    
    public void cumplirAnios(int anios){
        if (anios < 0){
            System.out.println("Los años cumplidos tienen que ser mayor a 0");
        } else {
            edad += anios;
        }
    }
}
