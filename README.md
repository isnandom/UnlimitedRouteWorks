![Unlimited Route Works (URW) · Programación I, UNITEC · Ruta de 12 pasos en un terreno de 6 × 9](assets/urw.png)

<p align="center">
  <a href="#en-la-consola">Demostración</a> ·
  <a href="#descarga-y-ejecución">Descargas</a> ·
  <a href="#cómo-encuentra-la-ruta">BFS</a> ·
  <a href="#simulaciones">Simulaciones</a> ·
  <a href="#arquitectura">Arquitectura</a> ·
  <a href="#desarrollo-en-equipo">Equipo</a>
</p>

**¿Qué pasa si cerramos el único paso entre dos mitades de un mapa?** En Unlimited Route Works basta con cambiar una casilla y repetir la búsqueda para verlo.

Desarrollamos **URW** en Java como proyecto final de **Programación I en UNITEC**. Queríamos pasar de recorrer una matriz a resolver un problema de navegación. En la consola diseñamos terrenos, buscamos caminos mínimos y comparamos resultados en mapas aleatorios. Es un modelo sencillo de la planificación de rutas que se estudia en robótica, logística, inteligencia artificial y navegación autónoma.

## En la consola

En este mapa de **6 × 9**, el origen `A` y el destino `B` están en la misma fila. Para cruzar la barrera de la columna 5 hay que bajar hasta la fila 5 y volver a subir.

| Paso abierto en (5, 5) | Paso cerrado en (5, 5) |
| :---: | :---: |
| ![La ruta rodea los obstáculos y llega a B en 12 movimientos](assets/consola/ruta.png) | ![Con la barrera completa, la búsqueda termina sin encontrar una ruta](assets/consola/bloqueo.png) |
| **12 movimientos** · 37 posiciones exploradas | **Sin solución** · 21 posiciones exploradas |

El segundo intento termina antes porque solo puede explorar el lado izquierdo. En la consola, `.` indica una casilla libre, `#` un obstáculo y `*` un paso del recorrido.

<details>
<summary><strong>Ver el menú y reproducir la prueba</strong></summary>

<p align="center"><img src="assets/consola/menu.png" width="490" alt="Menú principal de URW con las opciones de terreno y navegación"></p>

1. Usa **1** para crear un terreno de 6 filas y 9 columnas. Con **3**, coloca el origen en `(2, 2)` y el destino en `(2, 8)`. La consola pide primero la fila y luego la columna, ambas desde 1.
2. Con **4**, coloca un obstáculo por turno en `(1, 5)`, `(2, 5)`, `(3, 5)`, `(4, 5)`, `(6, 5)`, `(3, 3)`, `(4, 3)`, `(5, 7)`, `(4, 7)`, `(1, 8)`, `(6, 2)` y `(3, 9)`.
3. Pulsa **8** para buscar. Agrega un obstáculo en `(5, 5)` y repite **8**. Para abrir el paso de nuevo, quita ese obstáculo con **5**.

El mapa inicial es de 5 × 5. Puedes elegir de 2 a 50 filas y columnas, consultar el terreno con **2**, añadir obstáculos aleatorios con **6** o quitarlos todos con **7**. El menú valida los enteros y sus límites. El mapa impide superponer los extremos o bloquearlos.

</details>

## Descarga y ejecución

**[Release v1.0.0](https://github.com/isnandom/UnlimitedRouteWorks/releases/tag/v1.0.0)** · 14 de diciembre de 2026 · **Java 26** como mínimo para ejecutar el JAR.

| Programa | Documentación técnica | Código fuente de GitHub |
| --- | --- | --- |
| [UnlimitedRouteWorks.jar](https://github.com/isnandom/UnlimitedRouteWorks/releases/download/v1.0.0/UnlimitedRouteWorks.jar) | [UnlimitedRouteWorks_Documentacion.zip](https://github.com/isnandom/UnlimitedRouteWorks/releases/download/v1.0.0/UnlimitedRouteWorks_Documentacion.zip) | [ZIP](https://github.com/isnandom/UnlimitedRouteWorks/archive/refs/tags/v1.0.0.zip) · [TAR.GZ](https://github.com/isnandom/UnlimitedRouteWorks/archive/refs/tags/v1.0.0.tar.gz) |

El [repositorio](https://github.com/isnandom/UnlimitedRouteWorks) es privado. Para descargar los archivos o clonar el proyecto necesitas una cuenta de GitHub con acceso.

**Con el JAR.** Descarga el programa y abre una terminal compatible con colores ANSI en la carpeta donde lo guardaste.

```bash
java -version
java -jar UnlimitedRouteWorks.jar
```

**Desde NetBeans.** Con Git y el JDK 26 instalados, clona el proyecto.

```bash
git clone https://github.com/isnandom/UnlimitedRouteWorks.git
cd UnlimitedRouteWorks
```

En Apache NetBeans, elige **File → Open Project**, selecciona la carpeta que contiene `build.xml` y `nbproject` y ejecuta **Run Project** (F6). La clase principal es `app.Main`.

**Javadoc.** Extrae el ZIP de documentación completo y abre `index.html` en el navegador. Allí puedes consultar las clases, atributos, constructores, métodos, parámetros y valores de retorno. Para regenerarlo, selecciona el proyecto en NetBeans y usa **Run → Generate Javadoc**. El índice se genera en `build/javadoc/index.html`.

## Cómo encuentra la ruta

La búsqueda en anchura (*Breadth-First Search*, BFS) explora por niveles. Primero visita las casillas a un paso de `A`, luego las que están a dos, y así sucesivamente. Como moverse en horizontal o en vertical cuesta lo mismo, un camino más corto habría llegado en un nivel anterior. La primera distancia asignada a cada casilla es la mínima.

![Distancias calculadas en el mapa de la demostración al avanzar tres niveles, al sacar B de la cola y al reconstruir el camino](assets/niveles.png)

1. **Preparar el mapa.** `Mapa` guarda el terreno en un `char[][]`. En otra matriz, `int[][] distancias`, `Navegacion` marca las casillas pendientes de descubrir con `-1` y el origen con `0`.
2. **Explorar por niveles.** Un `ArrayList<Coordenada>` funciona como cola. Cada `remove(0)` suma una posición explorada. Si es el destino, la búsqueda termina. En caso contrario, `obtenerVecinos` revisa arriba, abajo, izquierda y derecha, en ese orden. Solo entran en la cola los vecinos libres, dentro del mapa y aún sin distancia. Se les asigna la distancia actual más uno.
3. **Volver desde B.** `reconstruirRecorrido` elige el primer vecino con una unidad menos de distancia y lo inserta al principio de la lista hasta llegar a `A`. Si se agota la cola y `B` sigue en `-1`, la ruta queda vacía y la consola muestra «No disponible» como distancia.

**¿Por qué hay 39 casillas numeradas y solo 37 exploradas?** Cuando salió `B` de la cola, las casillas `(4, 8)` y `(5, 9)` ya tenían distancia, pero seguían en espera. El contador incluye a `B` y excluye esas dos posiciones.

<details>
<summary>Flujo de búsqueda y costo de usar ArrayList</summary>

```mermaid
flowchart TD
    A["Recibir mapa y encolar el origen"] --> B{"¿Quedan posiciones?"}
    B -->|Sí| C["Sacar la primera y contarla"]
    C --> D{"¿Es el destino?"}
    D -->|No| E["Asignar distancia y encolar vecinos nuevos"]
    E --> B
    D -->|Sí| F["Reconstruir el recorrido desde B"]
    B -->|No| G["Devolver una ruta vacía"]
```

Cada casilla entra en la cola como máximo una vez. Aun así, `remove(0)` desplaza los elementos restantes y `add(0, vecino)` hace algo parecido durante la reconstrucción. Para un mapa de *N* casillas, una cota superior conservadora de esta búsqueda es **O(N²)** en tiempo y **O(N)** en espacio auxiliar.

</details>

## Simulaciones

Con **9** eliges de 1 a 100 simulaciones por lote, las dimensiones y la cantidad de obstáculos (desde cero hasta llenar todas las casillas salvo los extremos). Cada intento crea un mapa nuevo con `A` arriba a la izquierda y `B` abajo a la derecha. `Random` genera las coordenadas y `Mapa` descarta los intentos repetidos o sobre los extremos. Después de cada búsqueda, `Simulacion` guarda la `Ruta`. El mapa manual se conserva.

<p align="center"><img src="assets/consola/reporte.png" width="495" alt="Reporte del lote de diez búsquedas con cinco éxitos, distancia media de 13 movimientos y 23,10 posiciones exploradas en promedio"></p>

En [este lote de 10 mapas de 6 × 9 con 15 obstáculos](assets/consola/lote.png), **5 de 10** búsquedas tuvieron éxito (**50 %**). El reporte de la opción **10** distingue dos promedios.

- **Distancia** — Los 13 movimientos de media corresponden a las cinco rutas encontradas. Un intento fallido carece de distancia y contarlo como cero reduciría artificialmente el promedio. Sin éxitos se muestra `N/D`.
- **Posiciones exploradas** — La media de 23,10 incluye los diez intentos. Descartar un mapa sin solución también requiere explorar casillas.

Agregar obstáculos puede cerrar caminos, pero su ubicación importa. Una sola barrera continua basta para aislar el destino. El porcentaje describe este lote y puede cambiar en la siguiente ejecución.

Los lotes se acumulan durante la sesión. Usa **11** para reiniciar las estadísticas antes de comparar configuraciones. La búsqueda manual de la opción **8** queda fuera del reporte.

## Arquitectura

En el paquete `app`, tanto la opción **8** como la **9** llaman a `Navegacion.buscarRuta(mapa)`. Lo que cambia es quién recibe el resultado.

```mermaid
flowchart TD
    M["Main"] -->|edita| T["Mapa"]
    M -->|ejecuta| N["Navegacion"]
    M -->|registra resultados en| S["Simulacion"]
    N -->|consulta| T
    N -->|devuelve| R["Ruta"]
    S -->|guarda| R
    T -->|origen y destino| C["Coordenada"]
    R -->|recorrido| C
```

| Clase | Responsabilidad |
| --- | --- |
| `Main` | Lee y valida entradas con `Scanner`, presenta el menú y coordina las operaciones. |
| `Mapa` | Administra el terreno y dibuja la ruta sobre una matriz auxiliar sin alterar los obstáculos. |
| `Coordenada` | Guarda fila y columna. Compara dos posiciones con `coincide`. |
| `Navegacion` | Obtiene los vecinos, ejecuta BFS y reconstruye el recorrido. |
| `Ruta` | Conserva el resultado, las posiciones exploradas y el recorrido. La distancia es el número de coordenadas menos uno cuando hay solución. |
| `Simulacion` | Acumula resultados en un `ArrayList<Ruta>`, calcula las métricas y reinicia el historial. |

La **programación orientada a objetos** nos permitió separar estas responsabilidades. Por ejemplo, `Mapa()` reutiliza `Mapa(5, 5)` mediante **sobrecarga de constructores**. `Ruta` protege su lista con **encapsulamiento** y devuelve una copia en `getRecorrido()`.

## Desarrollo en equipo

Trabajamos con Git, GitHub y GitHub Desktop. En `Entorno`, **[Denis Cabrera](https://github.com/isnandom)** desarrolló las coordenadas, el mapa y la interacción en consola. Al dibujar el recorrido vimos que estábamos repitiendo el código de impresión del terreno. Ahora `toString()` reutiliza `representarRecorrido(null)`.

En `Navegacion`, **[Manuel (@Manuel-RBA)](https://github.com/Manuel-RBA)** desarrolló la búsqueda, la reconstrucción de rutas y las estadísticas. Las primeras pruebas cubrieron un camino directo, un desvío y un mapa sin solución. Con esas pruebas pudimos integrar el motor en el menú y reutilizarlo en las simulaciones.

Las ramas nos permitieron trabajar por separado e integrar los avances en `main` mediante merges de avance rápido (*fast-forward*). En `Documentacion` completamos el Javadoc de las seis clases antes de publicar **v1.0.0**.
