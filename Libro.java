public class Libro {
    private String titulo;
    private String isbn;
    private boolean prestado;

    public Libro(String titulo, String isbn) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.prestado = false;
    }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public boolean isPrestado() { return prestado; }

    public void prestar() { prestado = true; }
    public void devolver() { prestado = false; }

    @Override
    public String toString() {
        return titulo + " (ISBN: " + isbn + ") - " + (prestado ? "Prestado" : "Disponible");
    }
}
