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
public class Ruta {
    
    // Atributos
    private boolean encontrada;
    private ArrayList<Coordenada> recorrido;
    private int distancia;
    private int exploradas;
    
    
    public Ruta(){
        encontrada = false;
        recorrido = new ArrayList<>();
        distancia = -1;
        exploradas = 0;
        
    }
    
    public Ruta(boolean encontrada, 
            ArrayList<Coordenada> recorrido, int posicionesExploradas){
        
        if(!encontrada || posicionesExploradas < 0 || recorrido == null){
            this.distancia = -1;
        } else{
            this.distancia = recorrido.size()-1;
        }
        
    }
    
    public boolean isEncontrada(){
        
    }

    public ArrayList<Coordenada> getRecorrido() {
        return recorrido;
    }

    public int getDistancia() {
        return distancia;
    }

    public int getExploradas() {
        return exploradas;
    }

    @Override
    public String toString() {
        return "Ruta{" + "distancia: " + distancia + " | Posiciones exploradas: " + exploradas + '}';
    }

    
    
}
