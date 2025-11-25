package menu;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import model.Autor;
import model.Libro;
import model.Prestamo;
import model.Socio;
import service.AutorService;
import service.LibroService;
import service.PrestamoService;
import service.SocioService;

public class MenuPrincipal {

    private final Scanner scanner = new Scanner(System.in);
    private final AutorService autorService = new AutorService();
    private final LibroService libroService = new LibroService();
    private final SocioService socioService = new SocioService();
    private final PrestamoService prestamoService = new PrestamoService();

    // Es el método que arranca el menú de la app

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    gestionarLibros();
                    break;
                case 2:
                    gestionarSocios();
                    break;
                case 3:
                    gestionarPrestamos();
                    break;
                case 0:
                    System.out.println("Cargando...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        }
    }

    private void mostrarMenu() {
        System.out.println("\n--- BIBLIOTECA CLI ---");
        System.out.println("1. Gestión de Libros");
        System.out.println("2. Gestión de Socios");
        System.out.println("3. Préstamos y Devoluciones");
        System.out.println("0. Salir");
        System.out.print("Elige opción: ");
    }

    // aqui va la gestion de libros

    private void gestionarLibros() {
        int opt = -1;
        while (opt != 0) {
            System.out.println("\n--- Gestión de Libros ---");
            System.out.println("1. Añadir nuevo libro");
            System.out.println("2. Buscar por ISBN");
            System.out.println("3. Buscar por título");
            System.out.println("4. Listar todos");
            System.out.println("5. Modificar libro");
            System.out.println("6. Eliminar libro (si no tiene préstamos activos)");
            System.out.println("0. Volver");
            System.out.print("Opción: ");

            try {
                opt = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opt = -1;
            }

            switch (opt) {
                case 1:
                    añadirLibro();
                    break;
                case 2:
                    buscarLibroPorIsbn();
                    break;
                case 3:
                    buscarLibroPorTitulo();
                    break;
                case 4:
                    listarLibros();
                    break;
                case 5:
                    modificarLibro();
                    break;
                case 6:
                    eliminarLibro();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void añadirLibro() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Título: ");
        String titulo = scanner.nextLine().trim();

        System.out.print("¿Autor existente? (s/n): ");
        String r = scanner.nextLine().trim();
        Integer autorId = null;

        if (r.equalsIgnoreCase("s")) {
            System.out.print("Id autor: ");
            autorId = Integer.parseInt(scanner.nextLine());
        } else {
            System.out.print("Nombre autor: ");
            String nombreA = scanner.nextLine();
            System.out.print("Nacionalidad: ");
            String nac = scanner.nextLine();
            Autor a = autorService.crearAutor(nombreA, nac);
            if (a != null)
                autorId = a.getId();
        }

        System.out.print("Año publicación (opcional): ");
        String anioS = scanner.nextLine();
        Integer anio = anioS.isBlank() ? null : Integer.parseInt(anioS);

        System.out.print("Cantidad total: ");
        int total = Integer.parseInt(scanner.nextLine());

        Libro l = new Libro(isbn, titulo, autorId, anio, total, total);
        boolean ok = libroService.crearLibro(l);
        System.out.println(ok ? "Libro creado." : "Error al crear libro.");
    }

    private void buscarLibroPorIsbn() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine().trim();
        Libro l = libroService.buscarPorIsbn(isbn);
        System.out.println(l != null ? l : "No encontrado.");
    }

    private void buscarLibroPorTitulo() {
        System.out.print("Texto título: ");
        String txt = scanner.nextLine().trim();
        List<Libro> lst = libroService.buscarPorTitulo(txt);
        if (lst.isEmpty())
            System.out.println("No se encontraron los libros.");
        else
            lst.forEach(System.out::println);
    }

    private void listarLibros() {
        List<Libro> lst = libroService.listar();
        if (lst.isEmpty())
            System.out.println("No hay libros.");
        else
            lst.forEach(System.out::println);
    }

    private void modificarLibro() {
        System.out.print("ISBN del libro a modificar: ");
        String isbn = scanner.nextLine().trim();

        Libro l = libroService.buscarPorIsbn(isbn);
        if (l == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        System.out.print("Nuevo título (" + l.getTitulo() + "): ");
        String t = scanner.nextLine();
        if (!t.isBlank())
            l.setTitulo(t);

        System.out.print("Nuevo año (" + l.getAnoPublicacion() + "): ");
        String an = scanner.nextLine();
        if (!an.isBlank())
            l.setAnoPublicacion(Integer.parseInt(an));

        System.out.print("Cantidad total (" + l.getCantidadTotal() + "): ");
        String ct = scanner.nextLine();
        if (!ct.isBlank())
            l.SetCantidadTotal(Integer.parseInt(ct));

        if (l.getCantidadDisponible() > l.getCantidadTotal())
            l.setCantidadDisponible(l.getCantidadTotal());

        boolean ok = libroService.actualizar(l);
        System.out.println(ok ? "Libro actualizado." : "Error al actualizar.");
    }

    private void eliminarLibro() {
        System.out.print("ISBN a eliminar: ");
        String isbn = scanner.nextLine().trim();
        boolean ok = libroService.eliminarSiSinPrestamos(isbn);
        System.out.println(ok ? "Eliminado." : "No se pudo eliminar (tiene préstamos activos o no existe).");
    }

    /* --------- la estión de Socios --------- */

    private void gestionarSocios() {
        int opt = -1;
        while (opt != 0) {
            System.out.println("\n--- Getión de Socios ---");
            System.out.println("1. Registrar nuevo socio");
            System.out.println("2. Buscar socio por DNI");
            System.out.println("3. Listar todos");
            System.out.println("4. Modificar socio");
            System.out.println("5. Dar de baja socio (si no tiene préstamos pendientes)");
            System.out.println("0. Volver");
            System.out.print("Opción: ");

            try {
                opt = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opt = -1;
            }

            switch (opt) {
                case 1:
                    registrarSocio();
                    break;
                case 2:
                    buscarSocioPorDni();
                    break;
                case 3:
                    listarSocios();
                    break;
                case 4:
                    modificarSocio();
                    break;
                case 5:
                    eliminarSocio();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void registrarSocio() {
        System.out.print("Nombre: ");
        String nom = scanner.nextLine().trim();
        System.out.print("Apellido: ");
        String ape = scanner.nextLine().trim();
        System.out.print("DNI: ");
        String dni = scanner.nextLine().trim();
        System.out.print("Teléfono: ");
        String tel = scanner.nextLine().trim();

//trim elimina espacios al inicio y al final
// nom variables

        Socio socio = new Socio(null, nom, ape, dni, tel);
        boolean ok = socioService.crearSocio(socio);
        System.out.println(ok ? "Socio registrado." : "Error al registrar socio.");
    }

    private void buscarSocioPorDni() {
        System.out.print("DNI: ");
        String dni = scanner.nextLine().trim();
        Socio s = socioService.buscarPorDni(dni);
        System.out.println(s != null ? socio : "No encontrado.");
    }

    private void listarSocios() {
        List<Socio> lst = socioService.listar();
        if (lst.isEmpty())
            System.out.println("No hay socios.");
        else
            list.forEach(System.out::println);

//sirve para imprimir todos los elementos de una lista, uno por uno, de manera rápida y elegante.

    }

    private void modificarSocio() {
        System.out.print("DNI del socio: ");
        String dni = scanner.nextLine().trim();

        Socio socio = socioService.buscarPorDni(dni);
        if (socio == null) {
            System.out.println("Socio no encontrado.");
            return;
        }

        System.out.print("Nombre (" + socio.getNombre() + "): ");
        String nombre = scanner.nextLine();
        if (!nombre.isBlank())
            socio.setNombre(nombre);

        System.out.print("Apellido (" + socio.getApellido() + "): ");
        String ape = scanner.nextLine();
        if (!ape.isBlank())
            socio.setApellido(ape);

        System.out.print("Telefono (" + socio.getTelefono() + "): ");
        String tel = scanner.nextLine();
        if (!tel.isBlank())
            socio.setTelefono(tel);

        boolean ok = socioService.actualizar(s);
        System.out.println(ok ? "Socio actualizado." : "Error al actualizar.");
    }

    private void eliminarSocio() {
        System.out.print("DNI del socio a eliminar: ");
        String dni = scanner.nextLine().trim();

        Socio socio = socioService.buscarPorDni(dni);
        if (socio == null) {
            System.out.println("No existe.");
            return;
        }

        boolean ok = socioService.eliminarSiSinPrestamos(socio.getId());
        System.out.println(ok ? "Socio eliminado." : "No se pudo eliminar (tiene préstamos pendientes).");
    }

    /* --------- Gestión de Préstamos --------- */

    private void gestionarPrestamos() {
        int opt = -1;
        while (opt != 0) {
            System.out.println("\n--- Préstamos y Devoluciones ---");
            System.out.println("1. Realizar préstamo");
            System.out.println("2. Devolver libro");
            System.out.println("3. Listar préstamos activos");
            System.out.println("4. Listar préstamos de un socio");
            System.out.println("0. Volver");
            System.out.print("Opción: ");

            try {
                opt = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opt = -1;
            }

            switch (opt) {
                case 1:
                    realizarPrestamo();
                    break;
                case 2:
                    devolverPrestamo();
                    break;
                case 3:
                    listarPrestamosActivos();
                    break;
                case 4:
                    listarPrestamosDeSocio();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void realizarPrestamo() {
        System.out.print("ISBN del libro: ");
        String isbn = scanner.nextLine().trim();

        System.out.print("DNI del socio: ");
        String dni = scanner.nextLine().trim();

        Socio socio = socioService.buscarPorDni(dni);
        if (socio == null) {
            System.out.println("Socio no encontrado.");
            return;
        }

        LocalDate hoy = LocalDate.now();
        System.out.print("Días de préstamo: ");
        int dias = Integer.parseInt(scanner.nextLine());
        LocalDate prev = hoy.plusDays(dias);

        boolean ok = prestamoService.realizarPrestamo(isbn, socio.getId(), hoy, prev);
        System.out.println(ok ? "Préstamo realizado." : "Error al realizar préstamo.");
    }

    private void devolverPrestamo() {
        System.out.print("Id de préstamo: ");
        int id = Integer.parseInt(scanner.nextLine());
        LocalDate hoy = LocalDate.now();

        boolean ok = prestamoService.devolverPrestamo(id, hoy);
        System.out.println(ok ? "Devolución registrada." : "Error al devolver.");
    }

    private void listarPrestamosActivos() {
        List<Prestamo> lst = prestamoService.listarActivos();
        if (list.isEmpty())
            System.out.println("No hay préstamos activos.");
        else
            list.forEach(System.out::println);
    }

    private void listarPrestamosDeSocio() {
        System.out.print("DNI del socio: ");
        String dni = scanner.nextLine().trim();

        Socio socio = socioService.buscarPorDni(dni);
        if (socio == null) {
            System.out.println("Socio no encontrado.");
            return;
        }

        List<Prestamo> lst = prestamoService.listarPorSocio(socio.getId());
        if (list.isEmpty())
            System.out.println("No hay préstamos para este socio.");
        else
            list.forEach(System.out::println);
    }

}
