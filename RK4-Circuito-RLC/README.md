# SCC-1017 Métodos Numéricos: RK4 Vectorial (Circuito RLC)
 
Implementación en Java del método de Runge-Kutta de 4to orden (RK4) en forma vectorial para resolver la respuesta libre de un circuito RLC serie.
 
## Archivos del proyecto
* `Main.java`: Clase principal que configura las condiciones iniciales y ejecuta las pruebas con distintos tamaños de paso ($h$).
* `RK4CircuitoRLC.java`: Clase con el modelo matemático del circuito, el integrador RK4 vectorial y la solución analítica exacta.
 
## Instrucciones de compilación y ejecución
1. Clonar el repositorio:
   ```bash
   git clone 
   cd RK4-Circuito-RLC
   ```
2. Compilar ambos archivos fuente:
   ```bash
   javac Main.java RK4CircuitoRLC.java
   ```
3. Ejecutar la clase principal:
   ```bash
   java Main
   ```
 