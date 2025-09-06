package prog2tp3;

public class registroDeMascotas {

    public static void main(String[] args) {
        Mascota a = new Mascota();
        a.setMascota("Matilda", "Dogo", 2);
        
        System.out.println(a.mostrarInfo());
        
        a.cumplirAnios(2);
        
        System.out.println(a.mostrarInfo());
    }

}
