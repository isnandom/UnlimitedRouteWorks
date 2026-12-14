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
public class Simulacion {
    
    //Atributos
    private ArrayList<Ruta> resultados;
    
    public Simulacion() {
    resultados = new ArrayList<>();
    
    }
    
    public void registrarResultado(Ruta ruta) {
        if (ruta != null) {
            resultados.add(ruta);
        }
    }
    
    public boolean reiniciarEstadisticas() {
        if (resultados.isEmpty()) {
            return false;
        }
        
        resultados.clear();
        return true;
    }

    public int getCantidadResultados() {
        return resultados.size();
    }
    
    public int contarExitos(){
        int exitos = 0;
        for (Ruta resultado : resultados) {
            if (resultado.isEncontrada()) exitos ++;
        }
        return exitos;
    }
    
    public double calcularTasaExito(){
        double tasaExito;
        if(resultados.isEmpty()) return -1;
        
        tasaExito = ((double)contarExitos() / getCantidadResultados())*100;
        return tasaExito;
    }
    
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
