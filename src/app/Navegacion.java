/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;

/**
 *
 * @author Manuel
 */
public class Navegacion {
    
    public Navegacion(){
        
    }
    //Constructores
    
    private ArrayList<Coordenada> obtenerVecinos(Mapa mapa, Coordenada actual){
        ArrayList<Coordenada> vecinos = new ArrayList<>();
        Coordenada arriba = new Coordenada(actual.getFila()-1, actual.getColumna());
        Coordenada abajo = new Coordenada(actual.getFila() + 1, actual.getColumna());
        Coordenada izquierda = new Coordenada(actual.getFila(), actual.getColumna() - 1);
        Coordenada derecha = new Coordenada(actual.getFila(), actual.getColumna() + 1);
        
        if (mapa.esValida(arriba) && mapa.esLibre(arriba)) {
            vecinos.add(arriba);
        }
        if (mapa.esValida(abajo)&& mapa.esLibre(abajo)) {
            vecinos.add(abajo);
        }
        if (mapa.esValida(izquierda) && mapa.esLibre(izquierda)) {
            vecinos.add(izquierda);
        }
        if (mapa.esValida(derecha) && mapa.esLibre(derecha)) {
            vecinos.add(derecha);
        }
        
        return vecinos;
    }
            
            
    public Ruta buscarRuta(Mapa mapa){
        if (mapa == null) {
            return new Ruta();
        }
        
        int[][] distancias = new int[mapa.getFilas()][mapa.getColumnas()];
        
        for (int i = 0; i < mapa.getFilas(); i++) {
            for (int j = 0; j < mapa.getColumnas(); j++) {
                distancias[i][j] = -1;
            }
        }
        Coordenada origen = mapa.getOrigen();
        
        distancias[origen.getFila()][origen.getColumna()] = 0;
        
        ArrayList<Coordenada> pendientes = new ArrayList<>();
        pendientes.add(origen);
        
        int exploradas = 0;
        
        while(!pendientes.isEmpty()){
            
            Coordenada actual = pendientes.remove(0);
            
            exploradas += 1;
            
            if (actual.coincide(mapa.getDestino())) {
                break;
            }
            
            ArrayList<Coordenada> vecinos = obtenerVecinos(mapa, actual);
            for (Coordenada vecino : vecinos) {
                
                if (distancias[vecino.getFila()][vecino.getColumna()] == -1) {
                    distancias[vecino.getFila()][vecino.getColumna()] =
                        distancias[actual.getFila()][actual.getColumna()] + 1;
                    pendientes.add(vecino);
                }
                
            }
           
        }
        Coordenada destino = mapa.getDestino();
        if (distancias[destino.getFila()][destino.getColumna()] == -1) {
            return new Ruta(false, new ArrayList<>(), exploradas);      
        }
        ArrayList<Coordenada> recorrido = reconstruirRecorrido(mapa, distancias);
        
        return new Ruta(true, recorrido, exploradas);
    }
    
    private ArrayList<Coordenada> reconstruirRecorrido(Mapa mapa,int[][] distancias){
        ArrayList<Coordenada> recorrido = new ArrayList<>();
        
        Coordenada actual = mapa.getDestino();
        boolean anteriorEncontrado;
        
            
        if (distancias[actual.getFila()][actual.getColumna()] != -1) {
            recorrido.add(actual);
            while(!actual.coincide(mapa.getOrigen())){
                anteriorEncontrado = false;
                ArrayList<Coordenada> vecinos = obtenerVecinos(mapa, actual);
                
                for (Coordenada vecino : vecinos) {

                    if (distancias[vecino.getFila()][vecino.getColumna()] == 
                            distancias[actual.getFila()][actual.getColumna()]-1) {
                        actual = vecino;
                        recorrido.add(0, vecino);
                        anteriorEncontrado = true;

                        break;
                    }
                }
                if (!anteriorEncontrado) {
                    return new ArrayList<>();
                }
            }
        }
        return recorrido;
        
    }
    
}
