public class BusquedaBinariaIterativa {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long tiempoInicio = System.nanoTime();
        int comparaciones = 0;

        if (datos != null) {
            int inicio = 0;
            int fin = datos.length - 1;

            while (inicio <= fin) {
                int medio = inicio + (fin - inicio) / 2;
                comparaciones++;

                if (datos[medio] == objetivo) {
                    long tiempo = System.nanoTime() - tiempoInicio;
                    return new ResultadoBusqueda(medio, comparaciones, tiempo);
                } else if (datos[medio] < objetivo) {
                    inicio = medio + 1;
                } else {
                    fin = medio - 1;
                }
            }
        }

        long tiempo = System.nanoTime() - tiempoInicio;
        return new ResultadoBusqueda(-1, comparaciones, tiempo);
    }
}
