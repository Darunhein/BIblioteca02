import java.time.LocalDate;
import java.util.Scanner;

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        // Inventario inicial
        biblioteca.agregarLibro(new Libro("El Quijote", "111"));
        biblioteca.agregarLibro(new Libro("Cien Años de Soledad", "222"));
        biblioteca.agregarLibro(new Libro("La Odisea", "333"));

        int opcion = -1;
        while (opcion != 0) {   // 🔄 menú repetitivo
            System.out.println("\n=== Menú Biblioteca ===");
            System.out.println("1. Consultar inventario");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    biblioteca.consultarInventario();
                    break;
                case 2:
                    System.out.print("Ingresa ISBN del libro: ");
                    String isbnPrestamo = sc.nextLine();
                    biblioteca.prestarLibro(isbnPrestamo);
                    break;
                case 3:
                    System.out.print("Ingresa ISBN del libro: ");
                    String isbnDevolucion = sc.nextLine();
                    System.out.print("Ingresa fecha límite (AAAA-MM-DD): ");
                    String fechaStr = sc.nextLine();
                    LocalDate fechaLimite = LocalDate.parse(fechaStr);
                    biblioteca.devolverLibro(isbnDevolucion, fechaLimite);
                    break;
                case 0:
                    System.out.println("👋 Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
