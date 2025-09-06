package prog2tp3;

public class gestionDeGallinas {

    public static void main(String[] args) {
        Gallina a = new Gallina();
        Gallina b = new Gallina();
        
        a.setGallina(1, 1);
        b.setGallina(2, 2);
        
        a.ponerHuevos(3);
        b.ponerHuevos(5);
        
        a.envejecer(2);
        b.envejecer(2);
        
        System.out.println(a.mostrarEstado() + "\n\n" + b.mostrarEstado());
    }

}
