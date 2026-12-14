/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;

/**
 * Busca una ruta con la menor cantidad de movimientos entre el origen y el destino.
 * Cada paso avanza una posición en horizontal o en vertical.
 *
 * @author Manuel
 */
public class Navegacion {
    
    /** Prepara la búsqueda de rutas para cualquier mapa. */
    public Navegacion(){
        
    }
    //Constructores
    
    /**
     * Revisa las posiciones de arriba, abajo, izquierda y derecha, en ese orden.
     * Descarta las que quedan fuera del terreno o tienen un obstáculo.
     *
     * @param mapa Terreno donde se buscan los vecinos.
     * @param actual Posición desde la que se quiere avanzar.
     * @return Vecinos libres, o una lista vacía si no hay adónde moverse.
     */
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
            
            
    /**
     * Busca la ruta más corta con una búsqueda en anchura (BFS).
     * La matriz de distancias empieza en {@code -1} para las posiciones a las que
     * aún no se ha llegado. El origen vale cero porque todavía no se ha dado ningún paso.
     * <p>El {@code ArrayList} de pendientes funciona como una cola. Se saca la primera
     * posición y se agregan al final los vecinos que aún tienen distancia {@code -1}.
     * A cada uno se le asigna la distancia actual más uno. Así se revisan primero
     * las posiciones más cercanas al origen y cada vecino se agrega una sola vez.</p>
     * <p>Una posición cuenta como explorada al sacarla de la lista, incluido el destino.
     * La búsqueda termina al sacar el destino o al quedarse sin pendientes.</p>
     *
     * @param mapa Terreno con los puntos y obstáculos definidos.
     * @return Resultado con el recorrido y las posiciones exploradas. Si no se llega al destino, el recorrido queda vacío. Con un mapa nulo se exploran cero posiciones.
     */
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
    
    /**
     * Retrocede desde el destino hasta el origen. En cada paso elige el primer
     * vecino cuya distancia sea una unidad menor que la actual y lo agrega al
     * inicio de la lista. Así el recorrido queda en orden de salida a llegada.
     *
     * @param mapa Terreno donde se hizo la búsqueda.
     * @param distancias Movimientos desde el origen hasta cada posición alcanzada.
     * @return Recorrido con ambos extremos, o una lista vacía si el destino quedó en {@code -1} o falta un paso anterior.
     */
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
