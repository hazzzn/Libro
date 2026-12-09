import java.util.Objects;

public class Libro {
    private String titulo;
    private String autor;
    private int anio;

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    @Override
    public String toString() {
        return "Libro: \"" + titulo + "\" | Autor: " + autor + " | Año: " + anio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Misma referencia en memoria
        if (o == null || getClass() != o.getClass()) return false; // Nulo o distinta clase
        Libro libro = (Libro) o;
        return anio == libro.anio &&
                Objects.equals(titulo, libro.titulo) &&
                Objects.equals(autor, libro.autor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor, anio);
    }
}
