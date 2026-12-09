import java.util.Locale;

public class MedidorTiempos {

    public int[] generarArregloOrdenado(int tamanio) {
        if (tamanio <= 0) {
            return new int[0];
        }
        int[] datos = new int[tamanio];
        for (int i = 0; i < tamanio; i++) {
            datos[i] = i * 2;
        }
        return datos;
    }

    public void ejecutarComparativa(
            int tamanio,
            int objetivo,
            BusquedaLineal lineal,
            BusquedaBinariaIterativa binIter,
            BusquedaBinariaRecursiva binRec) {
        int[] datos = generarArregloOrdenado(tamanio);

        System.out.println("Benchmark n=" + tamanio + ", objetivo=" + objetivo);
        imprimirResultado("  Lineal          ", lineal.buscar(datos, objetivo));
        imprimirResultado("  Binaria Iter.   ", binIter.buscar(datos, objetivo));
        imprimirResultado("  Binaria Rec.    ", binRec.buscar(datos, objetivo));
    }

    public static void imprimirResultado(String nombre, ResultadoBusqueda res) {
        System.out.println(
            nombre
                + " | indice=" + res.getIndice()
                + " | comparaciones=" + res.getComparaciones()
                + " | tiempo=" + String.format(Locale.US, "%.4f ms", res.getTiempoMilis())
        );
    }
}
