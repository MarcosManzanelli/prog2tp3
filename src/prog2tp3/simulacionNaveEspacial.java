package prog2tp3;

public class simulacionNaveEspacial {

    public static void main(String[] args) {
        NaveEspacial a = new NaveEspacial();
        a.setNave("Andrómeda", 50);

        a.avanzar(20);
        a.despegar();
        a.avanzar(15);
        a.recargarCombustible(70);

        System.out.println(a.mostrarEstado());
    }

}
