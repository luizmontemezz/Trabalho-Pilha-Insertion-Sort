import java.util.Comparator;

public class InsertionSort {

    public static void ordenar(Musica[] v, Comparator<Musica> criterio) {
        for (int i = 1; i < v.length; i++) {
            Musica chave = v[i];
            int j = i - 1;

            while (j >= 0 && criterio.compare(v[j], chave) > 0) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = chave;
        }
    }
}
