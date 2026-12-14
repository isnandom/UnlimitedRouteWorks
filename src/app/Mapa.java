/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Ferca
 */
public class Mapa {
    // Atributos
    private char[][] terreno;
    private int filas;
    private int columnas;
    
    private Coordenada origen;
    private Coordenada destino;
    
    private static Random rnd = new Random();
   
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
         

    @Override
    public String toString() {
        return representarRecorrido(null);
    }
    
    
}
