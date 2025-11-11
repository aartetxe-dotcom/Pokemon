package pokemon;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.Random;
public class unidad1 {

    // Ruta del fichero CSV
    private static final String FICHERO = "C:\\Users\\1AWA-2\\Documents\\progamacion\\pokemons.csv";

    // Arrays para guardar los datos
    private static String[] nombre;
    private static String[] tipo;
    private static int[] nivel;
    private static int[] ataque;
    private static int[] defensa;
    private static int[] velocidad;
    private static int totalPokemons;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Cargar datos del fichero al empezar
        System.out.println("Cargando datos del fichero...");
        try {
            cargarFichero();
            System.out.println("Se han cargado " + totalPokemons + " pokemon correctamente");
        } catch (FileNotFoundException e) {
        }

        // Bucle del menu principal
        int opcion;
        do {
            mostrarMenu();
            opcion = pedirOpcion(sc);

            switch (opcion) {
                case 0:
                    System.out.println("\nCerrando la Pokedex. Hasta pronto!");
                    break;

                case 1:
                    listarTodos();
                    break;

                case 2:
                    guardarEnFichero();
                    break;

                case 3:
                    consultarPokemon(sc);
                    break;

                case 4:
                    modificarPokemon(sc);
                    break;

                case 5:
                    buscarPorNombre(sc);
                    break;

                case 6:
                    mostrarRapidos();
                    break;

                case 7:
                    filtrarPorTipo(sc);
                    break;

                case 8:
                    batalla1(sc);
                    break;

                case 9:
                    batalla2(sc);
                    break;

                default:
                    System.out.println("Opcion no valida. Elige un numero del 0 al 9.");
            }

            if (opcion != 0) {
                System.out.println("\nPulsa ENTER para continuar...");
                sc.nextLine();
            }

        } while (opcion != 0);

        sc.close();
    }

    /* ================================================================ */
    /*                    LECTURA DEL FICHERO                           */
    /* ================================================================ */
    private static void cargarFichero() throws FileNotFoundException {
        File fichero = new File(FICHERO);
        Scanner lector = new Scanner(fichero);

        // Saltar la primera línea (cabecera)
        if (lector.hasNextLine()) {
            lector.nextLine();
        }

        // Contar cuántas líneas hay
        int contador = 0;
        while (lector.hasNextLine()) {
            lector.nextLine();
            contador++;
        }
        lector.close();

        // Crear los arrays con el tamaño necesario
        nombre = new String[contador];
        tipo = new String[contador];
        nivel = new int[contador];
        ataque = new int[contador];
        defensa = new int[contador];
        velocidad = new int[contador];
        totalPokemons = contador;

        // Volver a leer el fichero para guardar los datos
        lector = new Scanner(fichero);
        lector.nextLine(); // saltar cabecera otra vez

        int i = 0;
        while (lector.hasNextLine()) {
            String linea = lector.nextLine();
            String[] datos = linea.split(",");

            nombre[i] = datos[0].trim();
            tipo[i] = datos[1].trim();
            nivel[i] = Integer.parseInt(datos[2].trim());
            ataque[i] = Integer.parseInt(datos[3].trim());
            defensa[i] = Integer.parseInt(datos[4].trim());
            velocidad[i] = Integer.parseInt(datos[5].trim());

            i++;
        }
        lector.close();
    }

    /* ================================================================ */
    /*                    GUARDAR EN FICHERO                            */
    /* ================================================================ */
    private static void guardarEnFichero() {
        try {
            PrintWriter escritor = new PrintWriter(new File(FICHERO));

            // Escribir cabecera
            escritor.println("Nombre,Tipo,Nivel,Ataque,Defensa,Velocidad");

            // Escribir todos los pokemon
            for (int i = 0; i < totalPokemons; i++) {
                escritor.println(nombre[i] + "," + tipo[i] + "," + nivel[i] + "," +
                        ataque[i] + "," + defensa[i] + "," + velocidad[i]);
            }

            escritor.close();
            System.out.println("Datos guardados correctamente en " + FICHERO);

        } catch (IOException e) {
            System.out.println("ERROR al guardar el fichero: " + e.getMessage());
        }
    }

    /* ================================================================ */
    /*                         MENU                                     */
    /* ================================================================ */
    private static void mostrarMenu() {
        System.out.println("\n===============================================");
        System.out.println("           MENU POKEDEX");
        System.out.println("===============================================");
        System.out.println("0 - Salir");
        System.out.println("1 - Listar todos los Pokemon");
        System.out.println("2 - Guardar cambios en fichero");
        System.out.println("3 - Consultar Pokemon por nombre");
        System.out.println("4 - Modificar Pokemon");
        System.out.println("5 - Buscar por cadena en el nombre");
        System.out.println("6 - Mostrar Pokemon rapidos");
        System.out.println("7 - Filtrar por tipo");
        System.out.println("8 - Batalla (eliges los dos)");
        System.out.println("9 - Batalla con rival aleatorio");
        System.out.println("===============================================");
        System.out.print("Opcion: ");
    }

    private static int pedirOpcion(Scanner teclado) {
        int opcion = -1;
        if (teclado.hasNextInt()) {
            opcion = teclado.nextInt();
        }
        return opcion;
    }

    /*OPCION 1: LISTAR TODOS*/
    private static void listarTodos() {
        System.out.println("\n--- LISTADO DE POKEMON ---");
        System.out.println("Total: " + totalPokemons + " pokemon\n");

        for (int i = 0; i < totalPokemons; i++) {
            System.out.println((i + 1) + ". " + nombre[i] + "" + tipo[i] + "");
            System.out.println("   Nivel: " + nivel[i] + "Ataque: " + ataque[i] +
                    "Defensa: " + defensa[i] + " Velocidad: " + velocidad[i]);
            System.out.println();
        }
    }

    /*  OPCION 3: CONSULTAR POKEMON*/
    private static void consultarPokemon(Scanner sc) {
        System.out.print("\nIntroduce el nombre del Pokemon: ");
        String nombreBuscado = sc.nextLine();

        int posicion = buscarPorNombreExacto(nombreBuscado);

        if (posicion == -1) {
            System.out.println("No se ha encontrado ese Pokemon.");
        } else {
            System.out.println("DATOS DEL POKEMON");
            mostrarDatosPokemon(posicion);
        }
    }

    /*OPCION 4: MODIFICAR POKEMON*/
    private static void modificarPokemon(Scanner teclado) {
        System.out.print("Introduce el nombre del Pokemon a modificar:");
        String nombreBuscado = teclado.nextLine();

        int posicion = buscarPorNombreExacto(nombreBuscado);

        if (posicion == -1) {
            return;
        }

        System.out.println("Datos actuales:");
        mostrarDatosPokemon(posicion);

        System.out.println("Introduce los nuevos :");

        System.out.print("Nivel ("+nivel[posicion] + ": ");
        String entrada = teclado.nextLine();
        if (!entrada.isEmpty()) {
            nivel[posicion] = Integer.parseInt(entrada);
        }

        System.out.print("Ataque (" + ataque[posicion] + "): ");
        entrada = teclado.nextLine();
        if (!entrada.isEmpty()) {
            ataque[posicion] = Integer.parseInt(entrada);
        }

        System.out.print("Defensa (" + defensa[posicion] + "): ");
        entrada = teclado.nextLine();
        if (!entrada.isEmpty()) {
            defensa[posicion] = Integer.parseInt(entrada);
        }

        System.out.print("Velocidad (" + velocidad[posicion] + "): ");
        entrada = teclado.nextLine();
        if (!entrada.isEmpty()) {
            velocidad[posicion] = Integer.parseInt(entrada);
        }

        System.out.println("Pokemon modificado correctamente");
        System.out.println("Recuerda guardar los cambios");
    }

    /*OPCION 5: BUSCAR POR CADENA */
    private static void buscarPorNombre(Scanner sc) {
        System.out.print("ntroduce la cadena a buscar: ");
        String busqueda = sc.nextLine().toLowerCase();

        System.out.println("RESULTADOS DE LA BUSQUEDA");
        boolean encontrado = false;

        for (int i = 0; i < totalPokemons; i++) {
            if (nombre[i].toLowerCase().contains(busqueda)) {
                mostrarDatosPokemon(i);
                System.out.println();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se ha encontrado ningun Pokemon con esa cadena.");
        }
    }

    /*OPCION 6: POKEMON RAPIDOS*/
    private static void mostrarRapidos() {
        // Calcular la media de velocidad
        double suma = 0;
        for (int i = 0; i < totalPokemons; i++) {
            suma += velocidad[i];
        }
        double media = suma / totalPokemons;

        System.out.println("POKEMON RAPIDOS");
        System.out.println("Velocidad media: " + String.format("%.2f", media));
        System.out.println();

        boolean hayRapidos = false;
        for (int i = 0; i < totalPokemons; i++) {
            if (velocidad[i] > media) {
                System.out.println(nombre[i] + " - Velocidad: " + velocidad[i]);
                hayRapidos = true;
            }
        }

        if (!hayRapidos) {
            System.out.println("No hay Pokemon por encima de la media.");
        }
    }

    /* ================================================================ */
    /*                  OPCION 7: FILTRAR POR TIPO                      */
    /* ================================================================ */
    private static void filtrarPorTipo(Scanner teclado) {
        System.out.print("\nIntroduce el tipo a buscar: ");
        String tipoBuscado = teclado.nextLine().trim().toLowerCase();

        System.out.println("\n--- POKEMON DE TIPO " + tipoBuscado.toUpperCase() + " ---");
        boolean encontrado = false;

        for (int i = 0; i < totalPokemons; i++) {
            // El tipo puede ser multiple (ej: Fuego/Volador)
            String[] tipos = tipo[i].toLowerCase().split("/");

            for (int j = 0; j < tipos.length; j++) {
                if (tipos[j].trim().equals(tipoBuscado)) {
                    mostrarDatosPokemon(i);
                    System.out.println();
                    encontrado = true;
                    break;
                }
            }
        }

        if (!encontrado) {
            System.out.println("No hay Pokemon de ese tipo.");
        }
    }

    /* ================================================================ */
    /*                  OPCION 8: BATALLA 1                             */
    /* ================================================================ */
    private static void batalla1(Scanner teclado) {
        System.out.println("\n--- MODO BATALLA ---");

        System.out.print("Nombre del primer Pokemon: ");
        String nombre1 = teclado.nextLine().trim();
        int pos1 = buscarPorNombreExacto(nombre1);

        if (pos1 == -1) {
            System.out.println("Primer Pokemon no encontrado.");
            return;
        }

        System.out.print("Nombre del segundo Pokemon: ");
        String nombre2 = teclado.nextLine().trim();
        int pos2 = buscarPorNombreExacto(nombre2);

        if (pos2 == -1) {
            System.out.println("Segundo Pokemon no encontrado.");
            return;
        }

        // Calcular la media de stats de cada uno
        double media1 = (nivel[pos1] + ataque[pos1] + defensa[pos1] + velocidad[pos1]) / 4.0;
        double media2 = (nivel[pos2] + ataque[pos2] + defensa[pos2] + velocidad[pos2]) / 4.0;

        System.out.println("\n--- COMBATE ---");
        System.out.println(nombre[pos1] + " - Media de stats: " + String.format("%.2f", media1));
        System.out.println(nombre[pos2] + " - Media de stats: " + String.format("%.2f", media2));
        System.out.println();

        if (media1 > media2) {
            System.out.println("GANADOR: " + nombre[pos1]);
        } else if (media2 > media1) {
            System.out.println("GANADOR: " + nombre[pos2]);
        } else {
            System.out.println("EMPATE!");
        }
    }

    /* ================================================================ */
    /*                  OPCION 9: BATALLA 2                             */
    /* ================================================================ */
    private static void batalla2(Scanner teclado) {
        System.out.println("\n--- BATALLA CON RIVAL ALEATORIO ---");

        System.out.print("Nombre de tu Pokemon: ");
        String nombre1 = teclado.nextLine().trim();
        int pos1 = buscarPorNombreExacto(nombre1);

        if (pos1 == -1) {
            System.out.println("Pokemon no encontrado.");
            return;
        }

        // Elegir rival aleatorio (que no sea el mismo)
        Random random = new Random();
        int pos2;
        do {
            pos2 = random.nextInt(totalPokemons);
        } while (pos2 == pos1);

        System.out.println("Tu rival sera: " + nombre[pos2]);

        // Calcular medias
        double media1 = (nivel[pos1] + ataque[pos1] + defensa[pos1] + velocidad[pos1]) / 4.0;
        double media2 = (nivel[pos2] + ataque[pos2] + defensa[pos2] + velocidad[pos2]) / 4.0;

        System.out.println("\n--- COMBATE ---");
        System.out.println(nombre[pos1] + " - Media: " + String.format("%.2f", media1));
        System.out.println(nombre[pos2] + " - Media: " + String.format("%.2f", media2));
        System.out.println();

        int perdedor = -1;

        if (media1 > media2) {
            System.out.println("GANADOR: " + nombre[pos1]);
            perdedor = pos2;
        } else if (media2 > media1) {
            System.out.println("GANADOR: " + nombre[pos2]);
            perdedor = pos1;
        } else {
            System.out.println("EMPATE! No hay penalizacion.");
            return;
        }

        // Penalizar al perdedor con stats aleatorios
        int maxNivel = obtenerMaximo(nivel);
        int maxAtaque = obtenerMaximo(ataque);
        int maxDefensa = obtenerMaximo(defensa);
        int maxVelocidad = obtenerMaximo(velocidad);

        nivel[perdedor] = random.nextInt(maxNivel + 1);
        ataque[perdedor] = random.nextInt(maxAtaque + 1);
        defensa[perdedor] = random.nextInt(maxDefensa + 1);
        velocidad[perdedor] = random.nextInt(maxVelocidad + 1);

        System.out.println("\nEl perdedor ha sido debilitado!");
        System.out.println("Nuevos stats de " + nombre[perdedor] + ":");
        mostrarDatosPokemon(perdedor);
        System.out.println("\nRecuerda guardar los cambios (opcion 2).");
    }

    /* ================================================================ */
    /*                    METODOS AUXILIARES                            */
    /* ================================================================ */

    // Busca un pokemon por nombre exacto (ignora mayusculas)
    private static int buscarPorNombreExacto(String nombreBuscado) {
        for (int i = 0; i < totalPokemons; i++) {
            if (nombre[i].equalsIgnoreCase(nombreBuscado)) {
                return i;
            }
        }
        return -1; // no encontrado
    }

    // Muestra los datos de un pokemon
    private static void mostrarDatosPokemon(int posicion) {
        System.out.println("Nombre: " + nombre[posicion]);
        System.out.println("Tipo: " + tipo[posicion]);
        System.out.println("Nivel: " + nivel[posicion]);
        System.out.println("Ataque: " + ataque[posicion]);
        System.out.println("Defensa: " + defensa[posicion]);
        System.out.println("Velocidad: " + velocidad[posicion]);
    }

    // Obtiene el valor maximo de un array
    private static int obtenerMaximo(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }
}