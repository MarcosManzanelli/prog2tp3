package prog2tp3;

public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;
    
    public void setGallina(int idGallina, int edad){
        if(idGallina > 0 && edad > 0){
            this.idGallina = idGallina;
            this.edad = edad;
            huevosPuestos = 0;
            System.out.println("Gallina cargada correctamente.");
        } else {
            System.out.println("Ingresa los datos correctamente");
        }
    }
    public void ponerHuevos(int huevosPuestos){
        if(huevosPuestos > 0){
            this.huevosPuestos += huevosPuestos;
            System.out.println("Huevos cargados correctamente.");
        } else {
            System.out.println("Ingrese correctamente los huevos.");
        }
    }
    public void envejecer(int edad){
        if(edad > 0){
            this.edad += edad;
            System.out.println("Años cargados correctamente.");
        } else {
            System.out.println("Ingrese los años correctamente");
        }
    }
    public String mostrarEstado(){
        return "ID de Gallina: " + idGallina + "\nEdad: " + edad + 
                "\nHuevos Puestos: " + huevosPuestos;
    }
}
