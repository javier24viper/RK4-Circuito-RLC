public class Main {
    public static void main(String[] args) {
        RK4CircuitoRLC simulador = new RK4CircuitoRLC();
 
        double t0 = 0.0;
        int nPuntos = 25;
        double[] Y0 = {1.0, 0.0}; // Condiciones iniciales: q(0) = 1.0, q'(0) = 0.0
 
        // Ejecución 1: h = 0.2
        simulador.ejecutarSimulacion(t0, 0.2, nPuntos, Y0);
 
        // Ejecución 2: h = 0.1 (Nota experimental)
        simulador.ejecutarSimulacion(t0, 0.1, nPuntos, Y0);
 
        // Ejecución 3: h = 0.05 (Nota experimental)
        simulador.ejecutarSimulacion(t0, 0.05, nPuntos, Y0);
    }
}
