import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==========================================================
// UNIDAD 3: HERENCIA Y POLIMORFISMO
// ==========================================================
class MaterialBibliografico {
    // Atributos protegidos (protected) para que las subclases accedan directamente
    protected String titulo;
    protected String autor;
    protected Boolean disponible;

    public MaterialBibliografico(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Boolean consultarDisponibilidad() {
        return disponible;
    }

    public void actualizarDisponibilidad(Boolean estado) {
        this.disponible = estado;
    }

    // Método polimórfico que será sobrescrito por las subclases
    public int calcularDiasPrestamo() {
        return 7; // Días base por defecto
    }

    // Método polimórfico para mostrar datos
    public void mostrarInformacion() {
        String estadoTexto = disponible ? "Disponible" : "Prestado";
        System.out.println("Título: " + titulo + " | Autor: " + autor + " | Estado: " + estadoTexto);
    }
}

// ==========================================================
// UNIDAD 3: SUBCLASE 1 - LIBRO (HEREDA DE MATERIAL BIBLIOGRÁFICO)
// ==========================================================
class Libro extends MaterialBibliografico {
    private String genero;

    public Libro(String titulo, String autor, String genero) {
        super(titulo, autor); // Llamada al constructor de la superclase
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    // POLIMORFISMO POR SOBRESCRITURA (@Override)
    @Override
    public int calcularDiasPrestamo() {
        return 15; // Los libros se prestan por 15 días
    }

    @Override
    public void mostrarInformacion() {
        String estadoTexto = disponible ? "Disponible" : "Prestado";
        System.out.println("[LIBRO] Título: " + titulo + " | Autor: " + autor + " | Género: " + genero + " | Plazo: " + calcularDiasPrestamo() + " días | Estado: " + estadoTexto);
    }
}

// ==========================================================
// UNIDAD 3: SUBCLASE 2 - REVISTA (HEREDA DE MATERIAL BIBLIOGRÁFICO)
// ==========================================================
class Revista extends MaterialBibliografico {
    private int numeroEdicion;

    public Revista(String titulo, String autor, int numeroEdicion) {
        super(titulo, autor); // Llamada al constructor de la superclase
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    // POLIMORFISMO POR SOBRESCRITURA (@Override)
    @Override
    public int calcularDiasPrestamo() {
        return 5; // Las revistas tienen un plazo más corto (5 días)
    }

    @Override
    public void mostrarInformacion() {
        String estadoTexto = disponible ? "Disponible" : "Prestado";
        System.out.println("[REVISTA] Título: " + titulo + " | Editorial/Autor: " + autor + " | Edición N.º: " + numeroEdicion + " | Plazo: " + calcularDiasPrestamo() + " días | Estado: " + estadoTexto);
    }
}

// ==========================================================
// UNIDAD 3: SUPERCLASE USUARIO
// ==========================================================
class Usuario {
    protected String nombre;
    protected String apellido;
    protected String identificacion;
    protected List<Prestamo> prestamos;

    public Usuario(String nombre, String apellido, String identificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.identificacion = identificacion;
        this.prestamos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    // Método polimórfico para definir el límite según el tipo de usuario
    public int getLimitePrestamos() {
        return 3; // Regla base del caso de estudio: máximo 3 préstamos
    }

    public Boolean puedePrestar() {
        int prestamosActivos = 0;
        for (int i = 0; i < prestamos.size(); i++) {
            if (prestamos.get(i).isActivo()) {
                prestamosActivos++;
            }
        }
        return prestamosActivos < getLimitePrestamos();
    }

    public void agregarPrestamo(Prestamo prestamo) {
        if (puedePrestar()) {
            prestamos.add(prestamo);
        }
    }

    public void mostrarInformacion() {
        System.out.println("Usuario: " + nombre + " " + apellido + " | ID: " + identificacion + " | Límite: " + getLimitePrestamos() + " materiales");
    }
}

// ==========================================================
// UNIDAD 3: SUBCLASE ESTUDIANTE (HEREDA DE USUARIO)
// ==========================================================
class Estudiante extends Usuario {
    private String programaAcademico;

    public Estudiante(String nombre, String apellido, String identificacion, String programaAcademico) {
        super(nombre, apellido, identificacion);
        this.programaAcademico = programaAcademico;
    }

    @Override
    public int getLimitePrestamos() {
        return 3; // Límite estándar de 3 materiales para estudiantes
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[ESTUDIANTE] " + nombre + " " + apellido + " | ID: " + identificacion + " | Programa: " + programaAcademico + " | Máx. Préstamos: " + getLimitePrestamos());
    }
}

// ==========================================================
// UNIDAD 3: SUBCLASE PROFESOR (HEREDA DE USUARIO)
// ==========================================================
class Profesor extends Usuario {
    private String departamento;

    public Profesor(String nombre, String apellido, String identificacion, String departamento) {
        super(nombre, apellido, identificacion);
        this.departamento = departamento;
    }

    @Override
    public int getLimitePrestamos() {
        return 5; // Los profesores pueden solicitar hasta 5 materiales
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[PROFESOR] " + nombre + " " + apellido + " | ID: " + identificacion + " | Facultad: " + departamento + " | Máx. Préstamos: " + getLimitePrestamos());
    }
}

// ==========================================================
// CLASE PRESTAMO (ASOCIADA A LA SUPERCLASE MATERIAL BIBLIOGRÁFICO)
// ==========================================================
class Prestamo {
    private String id;
    private MaterialBibliografico material; // Polimorfismo: acepta Libro o Revista
    private String fechaPrestamo;
    private String fechaDevolucion;
    private String observaciones;
    private Boolean activo;

    public Prestamo(String id, MaterialBibliografico material, String fechaPrestamo, String observaciones) {
        this.id = id;
        this.material = material;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = "Pendiente";
        this.observaciones = observaciones;
        this.activo = true;
    }

    public String getId() {
        return id;
    }

    public MaterialBibliografico getMaterial() {
        return material;
    }

    public Boolean isActivo() {
        return activo;
    }

    public void registrar() {
        this.activo = true;
        this.material.actualizarDisponibilidad(false);
    }

    public void finalizar(String fechaDevolucion) {
        this.activo = false;
        this.fechaDevolucion = fechaDevolucion;
        this.material.actualizarDisponibilidad(true);
    }

    public void mostrarInformacion() {
        String estadoTexto = activo ? "Activo (Plazo: " + material.calcularDiasPrestamo() + " días)" : "Devuelto el " + fechaDevolucion;
        System.out.println("ID: " + id + " | Material: " + material.getTitulo() + " | Fecha: " + fechaPrestamo + " | Obs: " + observaciones + " | Estado: " + estadoTexto);
    }
}

// ==========================================================
// CLASE BIBLIOTECA (CON SOBRECARGA DE MÉTODOS - OVERLOADING)
// ==========================================================
class Biblioteca {
    private List<MaterialBibliografico> catalogo;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamos;
    private int contadorPrestamos;

    public Biblioteca() {
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        this.contadorPrestamos = 1;
    }

    public void registrarMaterial(MaterialBibliografico material) {
        catalogo.add(material);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public List<MaterialBibliografico> buscarPorTitulo(String titulo) {
        List<MaterialBibliografico> resultados = new ArrayList<>();
        for (int i = 0; i < catalogo.size(); i++) {
            MaterialBibliografico m = catalogo.get(i);
            if (m.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(m);
            }
        }
        return resultados;
    }

    public List<MaterialBibliografico> buscarPorAutor(String autor) {
        List<MaterialBibliografico> resultados = new ArrayList<>();
        for (int i = 0; i < catalogo.size(); i++) {
            MaterialBibliografico m = catalogo.get(i);
            if (m.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultados.add(m);
            }
        }
        return resultados;
    }

    // SOBRECARGA DE MÉTODOS (OVERLOADING) - Versión 1: Préstamo estándar
    public Boolean prestarMaterial(Usuario usuario, MaterialBibliografico material, String fecha) {
        return prestarMaterial(usuario, material, fecha, "Sin observaciones");
    }

    // SOBRECARGA DE MÉTODOS (OVERLOADING) - Versión 2: Préstamo con observaciones
    public Boolean prestarMaterial(Usuario usuario, MaterialBibliografico material, String fecha, String observaciones) {
        if (!material.consultarDisponibilidad()) {
            System.out.println("❌ Error: El material '" + material.getTitulo() + "' ya está prestado.");
            return false;
        }

        if (!usuario.puedePrestar()) {
            System.out.println("❌ Error: " + usuario.getNombre() + " ya alcanzó su límite máximo de " + usuario.getLimitePrestamos() + " préstamos activos.");
            return false;
        }

        String idPrestamo = "PRES-" + contadorPrestamos;
        contadorPrestamos++;

        Prestamo nuevoPrestamo = new Prestamo(idPrestamo, material, fecha, observaciones);
        nuevoPrestamo.registrar();

        usuario.agregarPrestamo(nuevoPrestamo);
        prestamos.add(nuevoPrestamo);

        System.out.println("🎉 Préstamo " + idPrestamo + " exitoso: '" + material.getTitulo() + "' (" + material.calcularDiasPrestamo() + " días de plazo).");
        return true;
    }

    public Boolean devolverMaterial(Prestamo prestamo, String fechaDevolucion) {
        if (prestamo == null || !prestamo.isActivo()) {
            System.out.println("❌ Error: El préstamo no existe o ya fue devuelto.");
            return false;
        }
        prestamo.finalizar(fechaDevolucion);
        System.out.println("✅ Devolución procesada para: " + prestamo.getMaterial().getTitulo());
        return true;
    }

    public Usuario buscarUsuarioPorId(String id) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getIdentificacion().equalsIgnoreCase(id)) {
                return usuarios.get(i);
            }
        }
        return null;
    }

    public List<MaterialBibliografico> getCatalogo() {
        return catalogo;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}

// ==========================================================
// PROGRAMA PRINCIPAL (MENÚ CON SELECCIÓN NUMÉRICA MÚLTIPLE)
// ==========================================================
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);

        inicializarDatos(biblioteca);

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=======================================================");
            System.out.println("  SISTEMA DE BIBLIOTECA - HERENCIA Y POLIMORFISMO (POO)");
            System.out.println("=======================================================");
            System.out.println("1. Ver catálogo completo (Libros y Revistas)");
            System.out.println("2. Ver usuarios registrados (Estudiantes y Profesores)");
            System.out.println("3. Buscar material por título");
            System.out.println("4. Prestar material (Selección por lista)");
            System.out.println("5. Devolver material (Selección por lista)");
            System.out.println("6. Demostración automática de Herencia y Polimorfismo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opcion = -1;
            }

            if (opcion == 1) {
                System.out.println("\n--- CATÁLOGO BIBLIOGRÁFICO (POLIMORFISMO EN ACCIÓN) ---");
                List<MaterialBibliografico> lista = biblioteca.getCatalogo();
                for (int i = 0; i < lista.size(); i++) {
                    // Cada subclase ejecuta su propio método mostrarInformacion() sobrescrito
                    lista.get(i).mostrarInformacion();
                }

            } else if (opcion == 2) {
                System.out.println("\n--- USUARIOS REGISTRADOS ---");
                List<Usuario> listaUsuarios = biblioteca.getUsuarios();
                for (int i = 0; i < listaUsuarios.size(); i++) {
                    listaUsuarios.get(i).mostrarInformacion();
                }

            } else if (opcion == 3) {
                System.out.print("\nIngrese el título a buscar: ");
                String t = scanner.nextLine();
                List<MaterialBibliografico> resultados = biblioteca.buscarPorTitulo(t);
                if (resultados.size() == 0) {
                    System.out.println("No se encontraron coincidencias.");
                } else {
                    for (int i = 0; i < resultados.size(); i++) {
                        resultados.get(i).mostrarInformacion();
                    }
                }

            } else if (opcion == 4) {
                System.out.println("\n--- SOLICITAR PRÉSTAMO ---");
                List<Usuario> usuarios = biblioteca.getUsuarios();
                for (int i = 0; i < usuarios.size(); i++) {
                    System.out.println((i + 1) + ". " + usuarios.get(i).getNombre() + " " + usuarios.get(i).getApellido() + " (Límite: " + usuarios.get(i).getLimitePrestamos() + ")");
                }
                System.out.print("Seleccione el número del Usuario: ");
                int selUser = Integer.parseInt(scanner.nextLine());

                if (selUser >= 1 && selUser <= usuarios.size()) {
                    Usuario userSeleccionado = usuarios.get(selUser - 1);

                    List<MaterialBibliografico> disponibles = new ArrayList<>();
                    List<MaterialBibliografico> todos = biblioteca.getCatalogo();
                    for (int i = 0; i < todos.size(); i++) {
                        if (todos.get(i).consultarDisponibilidad()) {
                            disponibles.add(todos.get(i));
                        }
                    }

                    if (disponibles.size() == 0) {
                        System.out.println("❌ No hay materiales disponibles.");
                    } else {
                        System.out.println("\nMateriales disponibles:");
                        for (int i = 0; i < disponibles.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            disponibles.get(i).mostrarInformacion();
                        }
                        System.out.print("Seleccione el número del material: ");
                        int selMat = Integer.parseInt(scanner.nextLine());

                        if (selMat >= 1 && selMat <= disponibles.size()) {
                            MaterialBibliografico matSeleccionado = disponibles.get(selMat - 1);
                            System.out.print("Ingrese fecha (DD/MM/AAAA): ");
                            String fecha = scanner.nextLine();
                            System.out.print("¿Desea agregar observaciones? (Deje vacío para préstamo estándar): ");
                            String obs = scanner.nextLine();

                            // Uso de Sobrecarga de Métodos (Overloading)
                            if (obs.trim().isEmpty()) {
                                biblioteca.prestarMaterial(userSeleccionado, matSeleccionado, fecha);
                            } else {
                                biblioteca.prestarMaterial(userSeleccionado, matSeleccionado, fecha, obs);
                            }
                        } else {
                            System.out.println("❌ Opción inválida.");
                        }
                    }
                } else {
                    System.out.println("❌ Usuario inválido.");
                }

            } else if (opcion == 5) {
                System.out.println("\n--- DEVOLVER MATERIAL ---");
                List<Usuario> usuarios = biblioteca.getUsuarios();
                for (int i = 0; i < usuarios.size(); i++) {
                    System.out.println((i + 1) + ". " + usuarios.get(i).getNombre() + " " + usuarios.get(i).getApellido());
                }
                System.out.print("Seleccione el número del Usuario: ");
                int selUser = Integer.parseInt(scanner.nextLine());

                if (selUser >= 1 && selUser <= usuarios.size()) {
                    Usuario userSeleccionado = usuarios.get(selUser - 1);
                    List<Prestamo> activos = new ArrayList<>();
                    for (int i = 0; i < userSeleccionado.getPrestamos().size(); i++) {
                        if (userSeleccionado.getPrestamos().get(i).isActivo()) {
                            activos.add(userSeleccionado.getPrestamos().get(i));
                        }
                    }

                    if (activos.size() == 0) {
                        System.out.println("El usuario no tiene préstamos activos.");
                    } else {
                        for (int i = 0; i < activos.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            activos.get(i).mostrarInformacion();
                        }
                        System.out.print("Seleccione el número del préstamo a devolver: ");
                        int selPrest = Integer.parseInt(scanner.nextLine());

                        if (selPrest >= 1 && selPrest <= activos.size()) {
                            System.out.print("Ingrese fecha de devolución (DD/MM/AAAA): ");
                            String fechaDev = scanner.nextLine();
                            biblioteca.devolverMaterial(activos.get(selPrest - 1), fechaDev);
                        } else {
                            System.out.println("❌ Opción inválida.");
                        }
                    }
                }

            } else if (opcion == 6) {
                demostrarHerenciaYPolimorfismo(biblioteca);
            } else if (opcion == 0) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción inválida.");
            }
        }
        scanner.close();
    }

    private static void inicializarDatos(Biblioteca b) {
        // Instancias de subclases de MaterialBibliografico (Libros y Revistas)
        b.registrarMaterial(new Libro("Cien Años de Soledad", "Gabriel García Márquez", "Realismo Mágico"));
        b.registrarMaterial(new Libro("Clean Code", "Robert C. Martin", "Tecnología"));
        b.registrarMaterial(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "Clásico"));
        b.registrarMaterial(new Revista("National Geographic", "NatGeo Society", 245));
        b.registrarMaterial(new Revista("Revista Investigación y Ciencia", "Prensa Científica", 512));

        // Instancias de subclases de Usuario (Estudiante y Profesor)
        b.registrarUsuario(new Estudiante("Julián David", "Álvarez Montoya", "1040758587", "Tecnología en Desarrollo de Software"));
        b.registrarUsuario(new Profesor("Daniela", "Rodríguez", "1020758123", "Ingeniería y Tecnología"));
    }

    private static void demostrarHerenciaYPolimorfismo(Biblioteca b) {
        System.out.println("\n--- PRUEBA DE HERENCIA, POLIMORFISMO Y LÍMITES ---");
        Usuario estudiante = b.buscarUsuarioPorId("1040758587"); // Límite: 3
        Usuario profesor = b.buscarUsuarioPorId("1020758123");   // Límite: 5

        MaterialBibliografico m1 = b.buscarPorTitulo("Cien Años").get(0);
        MaterialBibliografico m2 = b.buscarPorTitulo("Clean Code").get(0);
        MaterialBibliografico m3 = b.buscarPorTitulo("Don Quijote").get(0);
        MaterialBibliografico m4 = b.buscarPorTitulo("National Geographic").get(0);

        System.out.println("\n1. Préstamos para Estudiante Julián (Límite máximo: 3):");
        b.prestarMaterial(estudiante, m1, "22/11/2026"); // Método sobrecargado 1
        b.prestarMaterial(estudiante, m2, "22/11/2026", "Incluye guía de ejercicios"); // Método sobrecargado 2
        b.prestarMaterial(estudiante, m3, "22/11/2026");

        System.out.println("\nIntentando 4to préstamo para el Estudiante (Debe bloquearse):");
        b.prestarMaterial(estudiante, m4, "22/11/2026");

        System.out.println("\n2. Préstamo de Revista para Profesora Daniela (Plazo polimórfico de 5 días):");
        b.prestarMaterial(profesor, m4, "22/11/2026", "Material de apoyo para clase");
    }
}