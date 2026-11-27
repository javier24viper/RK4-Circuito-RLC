public class RK4CircuitoRLC {
 
    // Vector de derivadas F(t, Y) donde Y = y1 (carga) e Y = y2 (corriente)
    public static double[] evaluarSistema(double t, double[] Y) {
        double y1 = Y;
        double y2 = Y;
 
        // Sistema equivalente de primer orden
        double dy1 = y2;
        double dy2 = -y1 - 0.4 * y2;
 
        return new double[]{dy1, dy2};
    }
 
    // Suma vectorial escalada: res[i] = A[i] + factor * B[i]
    public static double[] sumaEscalada(double[] A, double factor, double[] B) {
        int n = A.length;
        double[] res = new double[n];
        for (int i = 0; i < n; i++) {
            res[i] = A[i] + factor * B[i];
        }
        return res;
    }
 
    // Solución analítica exacta proporcionada en la Actividad 3
    public static double solucionExacta(double t) {
        double wd = Math.sqrt(0.96);
        return Math.exp(-0.2 * t) * (Math.cos(wd * t) + (0.2 / wd) * Math.sin(wd * t));
    }
 
    // Método que ejecuta la simulación e imprime la tabla comparativa
    public void ejecutarSimulacion(double t0, double h, int nPuntos, double[] condicionesIniciales) {
        double[] Y = condicionesIniciales.clone();
        double t = t0;
 
        System.out.println("Simulación RK4 Vectorial con h = " + h);
        System.out.println("n\t t_n\t y1 (Carga)\t y2 (Corr)\t q_exacta\t Error Abs");
        System.out.println("--------------------------------------------------------------------------");
 
        double qEx0 = solucionExacta(t);
        System.out.printf("%d\t %.2f\t %.6f\t %.6f\t %.6f\t %.6e\n",
                0, t, Y, Y, qEx0, Math.abs(qEx0 - Y));
 
        for (int i = 0; i < nPuntos; i++) {
            double[] k1 = evaluarSistema(t, Y);
            double[] k2 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k1));
            double[] k3 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k2));
            double[] k4 = evaluarSistema(t + h, sumaEscalada(Y, h, k3));
 
            for (int j = 0; j < Y.length; j++) {
                Y[j] = Y[j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }
 
            t += h;
            double qEx = solucionExacta(t);
            double error = Math.abs(qEx - Y);
 
            System.out.printf("%d\t %.2f\t %.6f\t %.6f\t %.6f\t %.6e\n",
                    i + 1, t, Y, Y, qEx, error);
        }
        System.out.println();
    }
}