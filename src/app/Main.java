/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import java.util.Scanner;

/**
 * Maneja el menú de Unlimited Route Works. Desde la consola se puede editar
 * el terreno, buscar una ruta y consultar los resultados de las simulaciones.
 *
 * @author Ferca
 */
public class Main {
    
    /** Lector que comparten las opciones del menú. */
    static Scanner leer = new Scanner(System.in);
    
    /** Restablece el formato de la consola. */
    public static final String RESET = "\u001B[0m";
    /** Rojo para los mensajes de error. */
    public static final String ROJO = "\u001B[31m";
    /** Rojo en negrita para el título y la opción de salida. */
    public static final String ROJO_NEGRITA = "\u001B[1;31m";
    /** Verde para navegación y operaciones exitosas. */
    public static final String VERDE = "\u001B[32m";
    /** Color amarillo. */
    public static final String AMARILLO = "\u001B[33m";
    /** Azul para las opciones del terreno. */
    public static final String AZUL = "\u001B[34m";
    /** Morado para el mensaje de despedida. */
    public static final String MORADO = "\u001B[35m";
    /** Color cian. */
    public static final String CYAN = "\u001B[36m";
    /** Color blanco. */
    public static final String BLANCO = "\u001B[37m";
    /** Gris para la versión del programa. */
    public static final String GRIS = "\u001B[90m";
    /**
     * Empieza con un terreno de 5 por 5 y repite el menú hasta elegir la opción 0.
     * Las estadísticas se conservan aunque se cree otro terreno desde el menú.
     *
     * @param args Argumentos de inicio. El programa no los utiliza.
     */
    public static void main(String[] args) {
        int opcion;
        String mensaje_opcion = "Ingrese una opcion: ";
        
        Mapa terreno = new Mapa();
        Navegacion motor = new Navegacion();
        Simulacion simulacion = new Simulacion();
        
        mostrarEncabezado();
        
        do {
            System.out.println();
            mostrarMenu();
            
            // Ingresar opcion del menu
            opcion = leerEntero(leer, 0, 11, mensaje_opcion);
            
            if (opcion == 0) {
                System.out.println(MORADO + "GRACIAS POR USAR [URW] :)" + RESET);
                
            } else if (opcion == 1) {
                terreno = crearMapa(leer);
                
            } else if (opcion == 2) {
                System.out.println();
                System.out.println(terreno);
                
            } else if (opcion >= 3 && opcion <= 7) {
                editarMapa(leer, terreno, opcion);
                
            } else if (opcion == 8) {
                buscarYMostrar(terreno, motor);
                
            } else if (opcion == 9) {
                ejecutarSimulaciones(leer, motor, simulacion);
                
            } else if (opcion == 10) {
                if (simulacion.getCantidadResultados() > 0) {
                    System.out.println();
                    System.out.println(simulacion);
                    
                } else {
                    System.out.println(ROJO + "Aun no se han realizado simulaciones." + RESET);
                }
                
            } else {
                System.out.println();
                if (simulacion.reiniciarEstadisticas()) {
                    System.out.println(VERDE + "Estadisticas reiniciadas correctamente." + RESET);
                    
                } else {
                    System.out.println(ROJO + "No existen estadisticas para eliminar." + RESET);
                }
            }
           
            
            
            
        } while (opcion != 0);
        
        
    }
    
    /** Imprime el nombre y la versión de URW al iniciar. */
    private static void mostrarEncabezado() {
        String menu_encabezado = 
        """
        %s
        %s
                        
                        %s
        
                                %s
        
                                %s
        
        %s
        %s
        
        """;
        
        
        // Imprimir Encabezado
        System.out.printf(menu_encabezado, "=".repeat(53) , "=".repeat(53) 
                          , ROJO_NEGRITA + "UNLIMITED ROUTE WORKS" + RESET, ROJO_NEGRITA
                          + "(URW)" + RESET, GRIS + "V1.0" + RESET, "=".repeat(53)
                          , "=".repeat(53));
        
    }
    
    /** Muestra las opciones del terreno, la navegación y la salida. */
    private static void mostrarMenu() {        
                
        String menu_terreno = 
        """
                        %s        
        %s        
        %s Crear nuevo terreno
        %s Mostrar terreno
        %s Definir origen y destino
        %s Colocar obstaculo
        %s Quitar Obstaculo
        %s Generar obstaculos aleatorios
        %s Eliminar todos los obstaculos
        
        """;
        
        String menu_navegacion = 
        """
                        %s       
        %s        
        %s Buscar ruta optima
        %s Ejecutar simulaciones
        %s Mostrar estadisticas
        %s Reiniciar estadisticas
        
        """;
        
        String seccion_salir = 
        """
        %s
        %s Salir del Programa
        %s 
        
        """;
        
        // Imprimir segundo menu
        System.out.printf(menu_terreno, AZUL + "GESTION DEL TERRENO" + RESET,
                          "-".repeat(53), AZUL + "[1]" + RESET, AZUL + "[2]" 
                          + RESET, AZUL + "[3]" + RESET, AZUL + "[4]" + RESET,
                          AZUL + "[5]" + RESET, AZUL + "[6]" + RESET, AZUL + "[7]" + RESET);
        
        // Imprimir tercer menu
        System.out.printf(menu_navegacion, VERDE + "MOTOR DE NAVEGACION"
                          + RESET, "-".repeat(53), VERDE + "[8]" + RESET, 
                          VERDE + "[9]" + RESET, VERDE + "[10]" + RESET, 
                          VERDE + "[11]" + RESET);
        
        // Imprimir menu de salir
        System.out.printf(seccion_salir, "=".repeat(53), ROJO_NEGRITA + "[0]"
                          + RESET, "=".repeat(53));        
    }
    
    /**
     * Pide el dato de nuevo si la línea está vacía, contiene algo distinto de
     * dígitos o pasa de diez caracteres. Antes de convertir el valor a {@code int},
     * lo compara con los límites usando un {@code long}.
     *
     * @param leer Lector de la consola.
     * @param min Menor valor permitido.
     * @param max Mayor valor permitido.
     * @param mensaje Texto que se muestra al pedir el número.
     * @return Entero entre ambos límites, incluidos los extremos.
     * @throws java.util.NoSuchElementException Si se agota la entrada antes de leer un valor válido.
     * @throws IllegalStateException Si el lector está cerrado.
     */
    private static int leerEntero(Scanner leer, int min, int max, String mensaje) {            
        String validar_entero;
        int entero = 0;
        boolean aceptado;

        do {
            aceptado = true;
            
            System.out.print(mensaje);
            validar_entero = leer.nextLine();

            if (validar_entero.isBlank()) {
                aceptado = false;
            }

            for (int i = 0; i < validar_entero.length(); i++) {
                if (!Character.isDigit(validar_entero.charAt(i))) {
                    aceptado = false;
                    break;
                }
            }

            if (!aceptado || validar_entero.length() > 10) {
                System.out.println("Error: Ingrese un numero entero valido\n");
                aceptado = false;

            } else {
                long numero = Long.parseLong(validar_entero);

                if (numero < min || numero > max) {
                    System.out.printf("Error: Ingrese un numero entre %d y %d%n%n", min, max);
                    aceptado = false;

                } else {
                    entero = (int) numero;
                }
            }

        } while (!aceptado);

        return entero;   
    }
    
    /**
     * Pide entre 2 y 50 filas y columnas para el nuevo terreno.
     *
     * @param leer Lector de la consola.
     * @return Mapa sin obstáculos con los puntos en esquinas opuestas.
     */
    private static Mapa crearMapa(Scanner leer) {
        String mensaje_filas = "Ingrese la cantidad de filas: ";  
        String mensaje_columnas = "Ingrese la cantidad de columnas: ";
             
        int filas = leerEntero(leer, 2, 50, mensaje_filas);       
        int columnas = leerEntero(leer, 2, 50, mensaje_columnas);
        
        return new Mapa(filas, columnas);
    }
    
    /**
     * Pide una fila y una columna dentro del terreno. A cada valor le resta uno
     * para pasar de la numeración de la consola a los índices de la matriz.
     *
     * @param leer Lector de la consola.
     * @param mapa Mapa que determina los límites de la posición.
     * @return Coordenada con índices desde cero.
     */
    private static Coordenada leerCoordenada(Scanner leer, Mapa mapa) {
        String mensaje_filas = "Ingrese la fila: ";  
        String mensaje_columnas = "Ingrese la columna: ";
        
        int fila = leerEntero(leer, 1, mapa.getFilas(), mensaje_filas);
        int columna = leerEntero(leer, 1, mapa.getColumnas(), mensaje_columnas);
        
        return new Coordenada(fila - 1, columna - 1);        
    }
    
    /**
     * Muestra el terreno y permite cambiar los puntos, colocar o quitar un
     * obstáculo, generar varios al azar o eliminarlos todos. Para generarlos,
     * primero calcula cuántos espacios quedan sin contar el origen ni el destino.
     * Si el cambio se realiza, vuelve a mostrar el mapa.
     *
     * @param leer Lector de la consola.
     * @param mapa Terreno que se va a editar.
     * @param opcion Opción del menú, de 3 a 7.
     */
    private static void editarMapa(Scanner leer, Mapa mapa, int opcion) {
        // 3 4 5 6
        
        System.out.println(mapa);
        System.out.println();
        
        switch (opcion) {
            
            case 3 -> {                
                
                System.out.println("Ingrese el nuevo origen");                
                Coordenada origen = leerCoordenada(leer, mapa);
                
                System.out.println();
                
                System.out.println("Ingrese el nuevo destino");
                Coordenada destino = leerCoordenada(leer, mapa);
                
                System.out.println();
                
                if (mapa.definirPuntos(origen, destino)) {
                    System.out.println(VERDE + "Se pudieron cambiar los puntos correctamente." + RESET);
                    
                    System.out.println(mapa);
                }
                else {
                    System.out.println(ROJO + "No se pudieron cambiar los puntos." + RESET);
                }
  
            } // Fin case 3            
                        
            case 4 -> {              
                
                Coordenada posicion = leerCoordenada(leer, mapa);
                
                System.out.println();
                
                if (mapa.colocarObstaculo(posicion)) {
                    System.out.println(VERDE + "Obstaculo colocado." + RESET);
                    
                    System.out.println(mapa);
                    
                } else {
                    System.out.println(ROJO + "No se pudo colocar el obstaculo." + RESET);
                }                
                
            } // Fin case 4            
                        
            case 5 -> {                
                
                Coordenada posicion = leerCoordenada(leer, mapa);
                
                System.out.println();
                
                if (mapa.quitarObstaculo(posicion)) {
                    System.out.println(VERDE + "Se pudo quitar el obstaculo correctamente." + RESET);
                    
                    System.out.println(mapa);
                    
                } else {
                    System.out.println(ROJO + "No se pudo quitar el obstaculo." + RESET);
                }
                
                
            } // Fin case 5            
                        
            case 6 -> {
                
                String mensaje_cambios = "Ingrese la cantidad de obstaculos aleatorios: ";
                
                int disponibles =  mapa.getColumnas() * mapa.getFilas() - 2 - mapa.contarObstaculos();
                
                if (disponibles == 0) {
                    System.out.println(ROJO + "No hay espacios disponibles." + RESET);
                    break;
                }
                
                int cantidad_cambios = leerEntero(leer, 1, disponibles, mensaje_cambios);
                
                System.out.println();
                
                if (mapa.generarObstaculos(cantidad_cambios)) {
                    System.out.printf(VERDE + "Se pudieron generar %d obstaculos "
                                      + "aleatorios correctamente.%n" + RESET, cantidad_cambios);
                    
                    System.out.println(mapa);
                    
                } else {
                    System.out.println(ROJO + "No se pudo generar los obstaculos." + RESET);
                }                       
                
            } // Fin case 6
            
            case 7 -> {
                if (mapa.eliminarObstaculos()) {                   
                    
                    System.out.println(VERDE + "Se eliminaron todos los obstaculos." + RESET);
                    
                    System.out.println(mapa);
                    
                } else {
                    System.out.println(ROJO + "El terreno no contiene obstaculos." + RESET);
                }
                
            }
        }
       
    }
    
    /**
     * Busca una ruta en el terreno actual e imprime el mapa y el resultado.
     * Si no hay solución, muestra el terreno sin marcar pasos. Esta búsqueda
     * no se suma a las estadísticas de las simulaciones.
     *
     * @param mapa Terreno actual.
     * @param motor Encargado de buscar la ruta.
     */
    private static void buscarYMostrar(Mapa mapa, Navegacion motor) {
        
        System.out.println();
        
        Ruta resultado = motor.buscarRuta(mapa);
        
        System.out.println(mapa.representarRecorrido(resultado.getRecorrido()));        
        System.out.println(resultado);
    }
    
    /**
     * Ejecuta de 1 a 100 búsquedas en terrenos nuevos del mismo tamaño, con
     * entre 2 y 50 filas y columnas. En cada intento se colocan al azar los
     * obstáculos solicitados, desde cero hasta llenar todos los espacios salvo
     * el origen y el destino. Se guarda cada resultado sin cambiar el terreno del menú.
     *
     * @param leer Lector de la consola.
     * @param motor Encargado de buscar la ruta en cada terreno.
     * @param simulacion Registro al que se agregan los resultados.
     */
    private static void ejecutarSimulaciones(Scanner leer, Navegacion motor, Simulacion simulacion) {
        
        String mensaje_simulaciones = "Ingrese la cantidad de simulaciones: ";
        String mensaje_filas = "Ingrese la cantidad de filas: ";
        String mensaje_columnas = "Ingrese la cantidad de columnas: ";
        String mensaje_obstaculos = "Ingrese la cantidad de obstaculos: ";
        
        int cantidad = leerEntero(leer, 1, 100, mensaje_simulaciones);        
        System.out.println();
        
        int filas = leerEntero(leer, 2, 50, mensaje_filas);        
        System.out.println();
        
        int columnas = leerEntero(leer, 2, 50, mensaje_columnas);        
        System.out.println();
        
        int obstaculos = leerEntero(leer, 0, filas * columnas - 2, mensaje_obstaculos);
        System.out.println();
        
        for (int i = 0; i < cantidad; i++) {
            
            Mapa mapa = new Mapa(filas, columnas);
            
            if (obstaculos > 0) {
                mapa.generarObstaculos(obstaculos);
            }
            
            Ruta resultado = motor.buscarRuta(mapa);
            
            simulacion.registrarResultado(resultado);
            
            System.out.printf("Simulacion [%d/%d]: %s%n", i + 1, cantidad,
                              resultado.isEncontrada() ? VERDE + "Exitosa"
                              + RESET : ROJO + "Sin solucion" + RESET);
        }
        
        System.out.println(VERDE + "Simulaciones realizadas correctamente." + RESET);
    }    
    
}
