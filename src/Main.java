import model.Libro;
import repository.AutorRepository;
import repository.LibroRepository;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AutorRepository autorRepo = new AutorRepository();
        LibroRepository libroRepo = new LibroRepository();

        while (true) {
            System.out.println("\n=== MENÚ BIBLIOTECA ===");
            System.out.println("1. Registrar Autor");
            System.out.println("2. Registrar Libro");
            System.out.println("3. Listar Libros");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Nacionalidad: ");
                    String nac = sc.nextLine();

                    autorRepo.crearAutor(new model.Autor(nombre, nac));
                }

                case 2 -> {
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("ID Autor: ");
                    int autorId = sc.nextInt();

                    System.out.print("Año publicación: ");
                    int año = sc.nextInt();

                    System.out.print("Cantidad total: ");
                    int total = sc.nextInt();

                    Libro libro = new Libro(isbn, titulo, autorId, año, total, total);
                    libroRepo.agregarLibro(libro);
                }

                case 3 -> {
                    System.out.println("\n--- LIBROS ---");
                    libroRepo.listarLibros().forEach(System.out::println);
                }

                case 0 -> {
                    System.out.println("Chao mano 😎🔥");
                    return;
                }

                default -> System.out.println("Opción inválida");
            }
        }
    }
}
