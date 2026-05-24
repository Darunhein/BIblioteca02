import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> inventario = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        inventario.add(libro);
    }

    public void consultarInventario() {
        System.out.println("\n=== Inventario ===");
        for (Libro l : inventario) {
            System.out.println(l);
        }
    }

    public void prestarLibro(String isbn) {
        for (Libro l : inventario) {
            if (l.getIsbn().equals(isbn) && !l.isPrestado()) {
                l.prestar();
                System.out.println("✅ Libro prestado: " + l.getTitulo());
                return;
            }
        }
        System.out.println("⚠️ No se encontró el libro o ya está prestado.");
    }

    public void devolverLibro(String isbn, LocalDate fechaLimite) {
        for (Libro l : inventario) {
            if (l.getIsbn().equals(isbn) && l.isPrestado()) {
                l.devolver();
                System.out.println("📚 Libro devuelto: " + l.getTitulo());
                if (fechaLimite.isBefore(LocalDate.now())) {
                    System.out.println("💸 Multa: devolución retrasada.");
                }
                return;
            }
        }
        System.out.println("⚠️ No se encontró el libro o no estaba prestado.");
    }
}
