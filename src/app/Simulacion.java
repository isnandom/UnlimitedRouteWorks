/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.ArrayList;


/**
 * Reúne los resultados de las simulaciones para comparar cuántas búsquedas
 * tuvieron éxito, cuántos movimientos hicieron y cuántas posiciones exploraron.
 *
 * @author Manuel
 */
public class Simulacion {
    
    //Atributos
    /** Resultados acumulados, tanto de búsquedas exitosas como de intentos sin solución. */
    private ArrayList<Ruta> resultados;
    
    /** Inicia el registro sin resultados. */
    public Simulacion() {
    resultados = new ArrayList<>();
    
    }
    
    /**
     * Agrega el resultado de una búsqueda. Si se recibe {@code null}, lo ignora.
     *
     * @param ruta Resultado que se quiere guardar.
     */
    public void registrarResultado(Ruta ruta) {
        if (ruta != null) {
            resultados.add(ruta);
        }
    }
    
    /**
     * Vacía la lista para empezar el conteo de nuevo.
     *
     * @return {@code true} si se borraron resultados o {@code false} si la lista ya estaba vacía.
     */
    public boolean reiniciarEstadisticas() {
        if (resultados.isEmpty()) {
            return false;
        }
        
        resultados.clear();
        return true;
    }

    /**
     * Incluye las búsquedas con y sin solución.
     *
     * @return Total de resultados registrados.
     */
    public int getCantidadResultados() {
        return resultados.size();
    }
    
    /**
     * Cuenta las búsquedas en las que se llegó al destino.
     *
     * @return Cantidad de rutas encontradas.
     */
    public int contarExitos(){
        int exitos = 0;
        for (Ruta resultado : resultados) {
            if (resultado.isEncontrada()) exitos ++;
        }
        return exitos;
    }
    
    /**
     * Divide las búsquedas exitosas entre el total y multiplica por 100.
     * Si se hicieron búsquedas y ninguna tuvo éxito, la tasa es 0 %.
     *
     * @return Porcentaje de éxito, o {@code -1} si todavía no hay resultados.
     */
    public double calcularTasaExito(){
        double tasaExito;
        if(resultados.isEmpty()) return -1;
        
        tasaExito = ((double)contarExitos() / getCantidadResultados())*100;
        return tasaExito;
    }
    
    /**
     * Suma las distancias de las rutas encontradas y divide entre la cantidad
     * de éxitos. Las búsquedas sin solución quedan fuera del cálculo.
     *
     * @return Promedio de movimientos, o {@code -1} si no se encontró ninguna ruta.
     */
    public double calcularDistanciaPromedio(){
        int exitos = contarExitos();
        int distanciaTotal = 0;
        
        
        for (int i = 0; i < resultados.size(); i++) {
             if (resultados.get(i).isEncontrada()) {
                distanciaTotal += resultados.get(i).getDistancia();
            }
        }
        if (exitos ==  0) {
            return -1;
        }
        return (double)distanciaTotal / exitos;
    }
    
    /**
     * Suma las posiciones exploradas en todas las búsquedas y divide entre
     * el total de resultados. También incluye los intentos sin solución.
     *
     * @return Promedio de posiciones exploradas, o {@code -1} si no hay resultados.
     */
    public double calcularExploradasPromedio(){
        
        
        int totalExploradas = 0;
        
        for (int i = 0; i < resultados.size(); i++) {
            totalExploradas += resultados.get(i).getPosicionesExploradas();
        }
        if (resultados.isEmpty()) {
            return -1;
        }
        return (double)totalExploradas / resultados.size();
    }

    /**
     * Arma el reporte con la tasa de éxito y los promedios a dos decimales.
     * Cada dato que no se pudo calcular aparece como {@code N/D}.
     *
     * @return Reporte de las simulaciones acumuladas.
     */
    @Override
    public String toString() {
        String tasa;
        String distancia;
        String exploradas;
            if (calcularTasaExito() == -1) {
                tasa = "N/D";
            } else {
                tasa = String.format("%.2f %%", calcularTasaExito());
            }

            if (calcularDistanciaPromedio() == -1) {
                distancia = "N/D";
            } else {
                distancia = String.format("%.2f movimientos", calcularDistanciaPromedio());
            }

            if (calcularExploradasPromedio() == -1) {
                exploradas = "N/D";
            } else {
                exploradas = String.format("%.2f", calcularExploradasPromedio());
            }
        String reporte = """
                        ========== REPORTE DE SIMULACION ==========
                        Total de busquedas: %d
                        Busquedas exitosas: %d
                        Tasa de exito: %s
                        Distancia promedio: %s
                        Posiciones exploradas promedio: %s
                        ===========================================
                        """;

    return String.format(reporte,
            getCantidadResultados(),
            contarExitos(),
            tasa,
            distancia,
            exploradas);

    }    
}
