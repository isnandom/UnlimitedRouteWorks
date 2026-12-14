/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 * Ubica una posición del terreno por su fila y columna.
 * En la matriz ambas empiezan en cero y en la consola se muestran desde uno.
 *
 * @author Ferca
 */
public class Coordenada {
    /** Fila dentro de la matriz. */
    private int fila;
    /** Columna dentro de la matriz. */
    private int columna;
    
    /** Crea la posición (0, 0). */
    public Coordenada() {
        this.fila = 0;
        this.columna = 0;
    }
    
    /**
     * Guarda los índices tal como se reciben. El mapa comprueba si están dentro del terreno.
     *
     * @param fila Índice de la fila.
     * @param columna Índice de la columna.
     */
    public Coordenada(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    /**
     * Indica la fila de la posición.
     *
     * @return Índice de la fila.
     */
    public int getFila() {
        return fila;
    }

    /**
     * Indica la columna de la posición.
     *
     * @return Índice de la columna.
     */
    public int getColumna() {
        return columna;
    }
    
    /**
     * Compara la fila y la columna de dos posiciones.
     *
     * @param otra Coordenada con la que se compara.
     * @return {@code true} si ambas coinciden. Si se recibe {@code null}, devuelve {@code false}.
     */
    public boolean coincide(Coordenada otra) {
        if (otra == null) {
            return false;
        }
        return otra.getColumna() == columna && otra.getFila() == fila;
    }

    /**
     * Ajusta los índices a la numeración que se ve en el terreno.
     *
     * @return Fila y columna numeradas desde uno.
     */
    @Override
    public String toString() {
        return String.format("Fila: %d | Columna: %d", fila +1, columna + 1);
    }
    
}
