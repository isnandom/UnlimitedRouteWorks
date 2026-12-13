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
            return null;
        }
        
        
        
    }
    
}
