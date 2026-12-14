/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;
import java.util.Random;

/**
 * Guarda el terreno, sus obstáculos y los puntos de origen y destino.
 * También permite mostrar el recorrido sin alterar las posiciones del mapa.
 *
 * @author Ferca
 */
public class Mapa {
    // Atributos
    /**
     * Matriz donde un punto indica una posición libre y {@code #} representa un obstáculo.
     */
    private char[][] terreno;
    /** Cantidad de filas del terreno. */
    private int filas;
    /** Cantidad de columnas del terreno. */
    private int columnas;
    
    /** Punto de partida del recorrido. */
    private Coordenada origen;
    /** Posición a la que se quiere llegar. */
    private Coordenada destino;
    
    /** Genera las filas y columnas al colocar obstáculos al azar. */
    private static Random rnd = new Random();
   
    // Constructores y Metodos
    /**
     * Crea un terreno libre con el origen en la esquina superior izquierda y el
     * destino en la inferior derecha. Si alguna medida queda fuera del rango
     * de 2 a 50, el terreno completo pasa a ser de 5 por 5.
     *
     * @param filas Cantidad de filas solicitadas.
     * @param columnas Cantidad de columnas solicitadas.
     */
    public Mapa(int filas, int columnas) {
        
        if (filas < 2 || filas > 50 || 
                        columnas < 2 || columnas > 50) {
            filas = 5;
            columnas = 5;
        }
        this.filas = filas;
        this.columnas = columnas;
        
        this.terreno = new char[filas][columnas];
        
        for (int i = 0; i < terreno.length; i++) {
            for (int j = 0; j < terreno[i].length; j++) {
                terreno[i][j] = '.';
            }
        }
        origen = new Coordenada();
        destino = new Coordenada(filas-1,columnas-1);
    }
    
    /** Crea un terreno de 5 por 5 sin obstáculos. */
    public Mapa() {
        this(5,5);
    }

    /**
     * Indica la altura del terreno.
     *
     * @return Cantidad de filas.
     */
    public int getFilas() {
        return filas;
    }

    /**
     * Indica el ancho del terreno.
     *
     * @return Cantidad de columnas.
     */
    public int getColumnas() {
        return columnas;
    }

    /**
     * Consulta el punto de partida.
     *
     * @return Origen actual.
     */
    public Coordenada getOrigen() {
        return origen;
    }

    /**
     * Consulta el punto de llegada.
     *
     * @return Destino actual.
     */
    public Coordenada getDestino() {
        return destino;
    }
    
    /**
     * Comprueba los límites de la matriz sin tomar en cuenta los obstáculos.
     *
     * @param posicion Coordenada que se quiere comprobar.
     * @return {@code true} si la posición existe y está dentro del terreno.
     */
    public boolean esValida(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        return posicion.getFila() >= 0 && 
               posicion.getFila() < filas && 
               posicion.getColumna() >= 0 && 
               posicion.getColumna() < columnas;        
    }  
    
    /**
     * Revisa si se puede pasar por la posición. El origen y el destino también cuentan como libres.
     *
     * @param posicion Coordenada que se quiere revisar.
     * @return {@code true} si es válida y no hay un obstáculo.
     */
    public boolean esLibre(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        return esValida(posicion) && terreno[posicion.
               getFila()][posicion.getColumna()] == '.';        
    }
    
    /**
     * Cambia ambos puntos solo si están libres y son distintos.
     * Si alguno no es válido, se conservan los dos puntos anteriores.
     *
     * @param origen Nuevo punto de partida.
     * @param destino Nuevo punto de llegada.
     * @return {@code true} si se cambiaron los puntos.
     */
    public boolean definirPuntos(Coordenada origen, Coordenada destino) {
        if (origen == null || destino == null) {
            return false;
        }
        
        if (esLibre(origen) && esLibre(destino)
                && !origen.coincide(destino)) {
            this.origen = origen;
            this.destino = destino;
            
            return true;
        }
        return false;
    }
    
    /**
     * Coloca un obstáculo en una posición libre, excepto en el origen o el destino.
     *
     * @param posicion Lugar donde se quiere colocar el obstáculo.
     * @return {@code true} si se pudo colocar.
     */
    public boolean colocarObstaculo(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        if (esLibre(posicion) && !posicion.coincide(origen) && !posicion.coincide(destino)) {
            terreno[posicion.getFila()][posicion.getColumna()] = '#';
            return true;
        }
        return false;
    }
    
    /**
     * Elimina un obstáculo del terreno si existe en la posición ingresada.
     *
     * @param posicion Coordenada que se quiere liberar.
     * @return {@code true} si se quitó un obstáculo.
     */
    public boolean quitarObstaculo(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        if (esValida(posicion) && terreno[posicion.getFila()][posicion.getColumna()] == '#') {
            terreno[posicion.getFila()][posicion.getColumna()] = '.';
            return true;
        }
        return false;        
    }
    
    
    /**
     * Recorre el terreno y cuenta las posiciones marcadas con {@code #}.
     *
     * @return Total de obstáculos en el mapa.
     */
    public int contarObstaculos() {
        int contador = 0;
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (terreno[i][j] == '#') {
                    contador++;
                }
            }
        }
        return contador;        
    }
    
    /**
     * Escoge posiciones al azar hasta colocar la cantidad solicitada.
     * Para saber cuántos obstáculos caben, descuenta los que ya existen,
     * el origen y el destino. Solo cuenta los que logra colocar.
     *
     * @param cantidad Número de obstáculos nuevos.
     * @return {@code false} si se pide menos de uno o se supera el espacio disponible. En otro caso, {@code true}.
     */
    public boolean generarObstaculos(int cantidad) {
        if (cantidad < 1 || cantidad > filas * columnas - 2 - contarObstaculos()) {
            return false;
        }
        
        
        int contador_obstaculos = 0;
        int columna_random;
        int fila_random;
        
        while (contador_obstaculos < cantidad) {
            columna_random = rnd.nextInt(0, columnas);
            fila_random = rnd.nextInt(0, filas);
            
            if (colocarObstaculo(new Coordenada(fila_random,columna_random))) {
                contador_obstaculos ++;
            }          
            
        }
        return true;        
    }
    
        /**
         * Deja libre el terreno y conserva el origen y el destino.
         *
         * @return {@code true} si había obstáculos y se eliminaron.
         */
        public boolean eliminarObstaculos() {
        if (contarObstaculos() == 0) {
            return false;
        }

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                terreno[i][j] = '.';
            }
        }

        return true;
    }
    
    /**
     * Marca el recorrido en una matriz aparte para mantener intacto el terreno.
     * Solo toma en cuenta las posiciones libres. El origen (A) y el destino (B)
     * se ven incluso si forman parte del recorrido.
     *
     * @param ruta Posiciones del recorrido, o {@code null} para mostrar solo el mapa.
     * @return Terreno numerado con los pasos intermedios marcados con {@code *}.
     */
    public String representarRecorrido(ArrayList<Coordenada> ruta) {
        
        boolean[][] recorrido = new boolean[filas][columnas];
        
        if (ruta != null) {
            
            for (int i = 0; i < ruta.size(); i++) {
            Coordenada posicion = ruta.get(i);
            
                if (esLibre(posicion)) {
                    recorrido[posicion.getFila()][posicion.getColumna()] = true;
                }
            }            
        }
        
        String representar_string = "     ";
        
        for (int i = 0; i < columnas; i++) {
            representar_string += String.format("%5d", i+1);
        }
        representar_string += "\n";
        
        for (int i = 0; i < filas; i++) {
            representar_string += String.format("%5d", i+1);
            for (int j = 0; j < columnas; j++) {
                
                Coordenada actual = new Coordenada(i,j);
                
                if (actual.coincide(origen)) {
                    representar_string += "\u001B[34m" + String.format("%5s", "A") + "\u001B[0m";
                    
                } else if (actual.coincide(destino)) {
                    representar_string += "\u001B[34m" + String.format("%5s", "B") + "\u001B[0m";
                    
                } else if (recorrido[i][j]) {
                    representar_string += "\u001B[32m" + String.format("%5s", "*") + "\u001B[0m";
                    
                } else if (terreno[i][j] == '#') {
                    representar_string += "\u001B[31m" + String.format("%5s", terreno[i][j]) + "\u001B[0m";
                }  
                
                else {
                    representar_string += String.format("%5s", terreno[i][j]);
                }                
            }
            representar_string += "\n";
        }
        return representar_string;
    }
         

    /**
     * Muestra el mapa sin marcar un recorrido.
     *
     * @return Terreno con el origen, el destino y los obstáculos.
     */
    @Override
    public String toString() {
        return representarRecorrido(null);
    }
    
    
}
