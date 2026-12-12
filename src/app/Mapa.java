/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author Ferca
 */
public class Mapa {
    // Atributos
    private char[][] terreno;
    private int filas;
    private int columnas;
    
    Coordenada origen;
    Coordenada destino;
   
    // Constructores y Metodos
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
    
    public Mapa() {
        this(5,5);
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public Coordenada getOrigen() {
        return origen;
    }

    public Coordenada getDestino() {
        return destino;
    }
    
    public boolean esValida(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        return posicion.getFila() >= 0 && 
               posicion.getFila() < filas && 
               posicion.getColumna() >= 0 && 
               posicion.getColumna() < columnas;        
    }  
    
    public boolean esLibre(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        return esValida(posicion) && terreno[posicion.
               getFila()][posicion.getColumna()] == '.';        
    }
    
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
    
    public boolean colocarObstaculos(Coordenada posicion) {
        if (posicion == null) {
            return false;
        }
        
        if (esLibre(posicion) && !posicion.coincide(origen) && !posicion.coincide(destino)) {
            terreno[posicion.getFila()][posicion.getColumna()] = '#';
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String terreno_string = "    ";
        
        for (int i = 0; i < columnas; i++) {
            terreno_string += String.format("%5d", i+1);
        }
        terreno_string += "\n";
        
        for (int i = 0; i < terreno.length; i++) {
            terreno_string += String.format("%5d", i+1);
            for (int j = 0; j < terreno[i].length; j++) {
                
                Coordenada actual = new Coordenada(i,j);
                
                if (actual.coincide(origen)) {
                    terreno_string += String.format("%5s", "A ");
                    
                } else if (actual.coincide(destino)) {
                    terreno_string += String.format("%5s", "B ");
                } else {
                    terreno_string += String.format("%5s", ". ");
                }
                
            }
            terreno_string += "\n";
        }
        return terreno_string;        
    }
    
    
}
