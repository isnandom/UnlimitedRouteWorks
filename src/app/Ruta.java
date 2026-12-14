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
    private int posicionesExploradas;
    
    
    public Ruta(){
        encontrada = false;
        recorrido = new ArrayList<>();
        distancia = -1;
        posicionesExploradas = 0;
        
    }
    
    public Ruta(boolean encontrada, 
            ArrayList<Coordenada> recorrido, int posicionesExploradas){
        
        if (posicionesExploradas < 0) {
            this.posicionesExploradas = 0;
            
        } else {
            this.posicionesExploradas = posicionesExploradas;
        }
        
        if(!encontrada || posicionesExploradas < 0 ||
                recorrido == null || recorrido.isEmpty()){
            
            this.encontrada = false;
            this.recorrido = new ArrayList<>();
            this.distancia = -1;
            
        } else{
            this.encontrada = true;
            this.recorrido = new ArrayList<>(recorrido);
            this.distancia = recorrido.size()-1;
        }
    }
    
    public boolean isEncontrada(){
        return encontrada;
    }

    public ArrayList<Coordenada> getRecorrido() {
        return new ArrayList<>(recorrido);
    }

    public int getDistancia() { 
        return distancia;
    }

    public int getPosicionesExploradas() {
        return posicionesExploradas;
    }

    @Override
    public String toString() {
        
        String encontrada;
        String movimientos;
        if (this.encontrada) {
            movimientos = this.distancia + " movimientos";
            encontrada = "Si";
            
        }else{
            movimientos = "No disponible";
            encontrada = "No";
        }
        
        String resultados = """
                            ========== RESULTADO DE LA RUTA ==========
                            Ruta encontrada: %s
                            Distancia: %s
                            Posiciones exploradas: %d
                            ==========================================
                            """;
        
        return String.format(resultados, encontrada,
                movimientos,this.posicionesExploradas);
    }

    
    
}
