/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

/**
 *
 * @author Ferca
 */
public class UnlimitedRouteWorks {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //Prueba camino directo
        Mapa mapa = new Mapa(6, 6);
        Navegacion navegacion = new Navegacion();

        // Primera barrera
        mapa.colocarObstaculo(new Coordenada(1, 0));
        mapa.colocarObstaculo(new Coordenada(1, 1));

        // Segunda barrera
        mapa.colocarObstaculo(new Coordenada(1, 3));
        mapa.colocarObstaculo(new Coordenada(2, 3));

        // Tercera barrera
        mapa.colocarObstaculo(new Coordenada(3, 1));
        
        mapa.colocarObstaculo(new Coordenada(3, 2));

        // Obstáculo adicional
        mapa.colocarObstaculo(new Coordenada(4, 4));
        
        

        Ruta ruta = navegacion.buscarRuta(mapa);

        System.out.println(mapa.representarRecorrido(ruta.getRecorrido()));
        System.out.println(ruta);
        
        // Prueab camino con callejon sin salida
        Mapa mapa2 = new Mapa(6, 6);

        // Primera barrera
        mapa2.colocarObstaculo(new Coordenada(1, 0));
        mapa2.colocarObstaculo(new Coordenada(1, 1));

        // Segunda barrera
        mapa2.colocarObstaculo(new Coordenada(1, 3));
        mapa2.colocarObstaculo(new Coordenada(2, 3));

        // Tercera barrera
        mapa2.colocarObstaculo(new Coordenada(3, 1));
        
        mapa2.colocarObstaculo(new Coordenada(3, 2));

        // Obstáculo adicional
        mapa2.colocarObstaculo(new Coordenada(4, 4));
        mapa2.colocarObstaculo(new Coordenada(0, 3));
        

        Ruta ruta2 = navegacion.buscarRuta(mapa2);

        System.out.println(mapa2.representarRecorrido(ruta2.getRecorrido()));
        System.out.println(ruta2);
        
        // Prueab camino sin camino posible
        Mapa mapa3 = new Mapa(6, 6);

        // Primera barrera
        mapa3.colocarObstaculo(new Coordenada(1, 0));
        mapa3.colocarObstaculo(new Coordenada(1, 1));

        // Segunda barrera
        mapa3.colocarObstaculo(new Coordenada(1, 3));
        mapa3.colocarObstaculo(new Coordenada(2, 3));

        // Tercera barrera
        mapa3.colocarObstaculo(new Coordenada(3, 1));
        
        mapa3.colocarObstaculo(new Coordenada(3, 2));

        // Obstáculo adicional
        mapa3.colocarObstaculo(new Coordenada(4, 4));
        mapa3.colocarObstaculo(new Coordenada(0, 3));
        mapa3.colocarObstaculo(new Coordenada(0, 2));

        Ruta ruta3 = navegacion.buscarRuta(mapa3);

        System.out.println(mapa3.representarRecorrido(ruta3.getRecorrido()));
        System.out.println(ruta3);
        
    }
    
}
