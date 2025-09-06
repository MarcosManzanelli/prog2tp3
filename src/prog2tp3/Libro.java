package prog2tp3;

public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int añoPublicacion) {
        if (añoPublicacion > 0 && añoPublicacion <= 2025) {
            this.anioPublicacion = añoPublicacion;
        } else {
            System.out.println("Año de publicación inválido: " + añoPublicacion);
        }
    }

    public String mostrarInfo() {
        return "Título: " + titulo +
               "\nAutor: " + autor +
               "\nAño de publicación: " + anioPublicacion;
    }
}
