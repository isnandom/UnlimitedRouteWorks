/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import java.util.Scanner;

/**
 *
 * @author Ferca
 */
public class Main {
    
    static Scanner leer = new Scanner(System.in);
    
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String ROJO_NEGRITA = "\u001B[1;31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MORADO = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";
    public static final String GRIS = "\u001B[90m";
    /**
     * @param args the command line arguments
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
    
    private static Mapa crearMapa(Scanner leer) {
        String mensaje_filas = "Ingrese la cantidad de filas: ";  
        String mensaje_columnas = "Ingrese la cantidad de columnas: ";
             
        int filas = leerEntero(leer, 2, 50, mensaje_filas);       
        int columnas = leerEntero(leer, 2, 50, mensaje_columnas);
        
        return new Mapa(filas, columnas);
    }
    
    private static Coordenada leerCoordenada(Scanner leer, Mapa mapa) {
        String mensaje_filas = "Ingrese la fila: ";  
        String mensaje_columnas = "Ingrese la columna: ";
        
        int fila = leerEntero(leer, 1, mapa.getFilas(), mensaje_filas);
        int columna = leerEntero(leer, 1, mapa.getColumnas(), mensaje_columnas);
        
        return new Coordenada(fila - 1, columna - 1);        
    }
    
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
    
    private static void buscarYMostrar(Mapa mapa, Navegacion motor) {
        
        System.out.println();
        
        Ruta resultado = motor.buscarRuta(mapa);
        
        System.out.println(mapa.representarRecorrido(resultado.getRecorrido()));        
        System.out.println(resultado);
    }
    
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
