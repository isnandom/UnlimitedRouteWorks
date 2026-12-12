/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author Ferca
 */
public class Coordenada {
    private int fila;
    private int columna;
    
    public Coordenada() {
        this.fila = 0;
        this.columna = 0;
    }
    
    public Coordenada(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }
    
    public boolean coincide(Coordenada otra) {
        if (otra == null) {
            return false;
        }
        return otra.getColumna() == columna && otra.getFila() == fila;
    }

    @Override
    public String toString() {
        return String.format("Fila: %d | Columna: %d", fila +1, columna + 1);
    }
    
}
