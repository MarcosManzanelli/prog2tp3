package prog2tp3;

public class NaveEspacial {
    private String nombre;
    private int combustible;
    private final int MAX_COMBUSTIBLE = 100;

    public void setNave(String nombre, int combustible){
        if (nombre != null && combustible >= 0 && combustible <= MAX_COMBUSTIBLE){
            this.nombre = nombre;
            this.combustible = combustible;
            System.out.println("Nave cargada correctamente.");
        } else {
            System.out.println("Ingrese los datos correctamente.");
        }
    }

    public void despegar(){
        if (combustible >= 10){
            combustible -= 10;
            System.out.println("La nave " + nombre + " despegó. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para despegar.");
        }
    }

    public void avanzar(int distancia){
        int consumo = distancia * 2;
        if (combustible >= consumo){
            combustible -= consumo;
            System.out.println("La nave avanzó " + distancia + " unidades. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " unidades.");
        }       
    }

    public void recargarCombustible(int cantidad){
        if (cantidad > 0){
            if (combustible + cantidad <= MAX_COMBUSTIBLE){
                combustible += cantidad;
                System.out.println("Se recargaron " + cantidad + " unidades. Combustible actual: " + combustible);
            } else {
                combustible = MAX_COMBUSTIBLE;
                System.out.println("Se recargó al máximo. Combustible actual: " + combustible);
            }
        } else {
            System.out.println("Ingrese una cantidad correcta.");
        }       
    }

    public String mostrarEstado(){
        return "Nave: " + nombre + "\nCombustible: " + combustible + "/" + MAX_COMBUSTIBLE;
    }
}
