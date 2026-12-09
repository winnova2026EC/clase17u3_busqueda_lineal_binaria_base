public class BusquedaLineal {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicio = System.nanoTime();
        int comparaciones = 0;

        if (datos != null) {
            for (int i = 0; i < datos.length; i++) {
                comparaciones++;
                if (datos[i] == objetivo) {
                    long tiempo = System.nanoTime() - inicio;
                    return new ResultadoBusqueda(i, comparaciones, tiempo);
                }
            }
        }

        long tiempo = System.nanoTime() - inicio;
        return new ResultadoBusqueda(-1, comparaciones, tiempo);
    }
}
