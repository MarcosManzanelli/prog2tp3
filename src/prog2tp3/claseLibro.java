package prog2tp3;

public class claseLibro {

    public static void main(String[] args) {
        Libro a = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);

        a.setAnioPublicacion(-1500);

        a.setAnioPublicacion(1982);

        System.out.println(a.mostrarInfo());
    }

}
