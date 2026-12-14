/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;

/**
 * Guarda el resultado de una búsqueda, incluso cuando no se pudo llegar al destino.
 *
 * @author Manuel
 */
public class Ruta {
    
    // Atributos
    /** Indica si se encontró una ruta. */
    private boolean encontrada;
    /** Posiciones del recorrido en orden, desde el origen hasta el destino. */
    private ArrayList<Coordenada> recorrido;
    /** Cantidad de movimientos, o {@code -1} si no hay ruta. */
    private int distancia;
    /** Posiciones que se revisaron durante la búsqueda. */
    private int posicionesExploradas;
    
    
    /**
     * Crea un resultado sin ruta, con distancia {@code -1} y cero posiciones exploradas.
     */
    public Ruta(){
        encontrada = false;
        recorrido = new ArrayList<>();
        distancia = -1;
        posicionesExploradas = 0;
        
    }
    
    /**
     * Guarda una copia de la lista si se encontró una ruta y el recorrido tiene
     * al menos una posición. La distancia es el tamaño de la lista menos uno,
     * ya que el origen no cuenta como movimiento.
     * <p>Si el conteo de posiciones exploradas es negativo, se ajusta a cero y
     * se descarta la ruta. Cuando no hay ruta, la lista queda vacía y la distancia vale {@code -1}.</p>
     *
     * @param encontrada Indica si se llegó al destino.
     * @param recorrido Lista de posiciones obtenida en la búsqueda.
     * @param posicionesExploradas Cantidad de posiciones revisadas, aun si no hubo solución.
     */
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
    
    /**
     * Indica cómo terminó la búsqueda.
     *
     * @return {@code true} si se encontró una ruta.
     */
    public boolean isEncontrada(){
        return encontrada;
    }

    /**
     * Permite consultar los pasos sin modificar la lista original.
     *
     * @return Copia del recorrido, vacía si no hay ruta.
     */
    public ArrayList<Coordenada> getRecorrido() {
        return new ArrayList<>(recorrido);
    }

    /**
     * Consulta la longitud de la ruta.
     *
     * @return Cantidad de movimientos, o {@code -1} si no se encontró una ruta.
     */
    public int getDistancia() { 
        return distancia;
    }

    /**
     * Incluye las posiciones revisadas que quedaron fuera del recorrido final.
     *
     * @return Total de posiciones exploradas.
     */
    public int getPosicionesExploradas() {
        return posicionesExploradas;
    }

    /**
     * Prepara el resultado para la consola. Si no hubo solución, la distancia aparece como «No disponible».
     *
     * @return Resumen de la búsqueda con la distancia y las posiciones exploradas.
     */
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
