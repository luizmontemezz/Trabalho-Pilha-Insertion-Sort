import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Comparator;

public class Musica {

    public enum Prioridade {
        ALTA(1, "Alta"), MEDIA(2, "Média"), BAIXA(3, "Baixa");

        private final int peso;
        private final String rotulo;

        Prioridade(int peso, String rotulo) {
            this.peso = peso;
            this.rotulo = rotulo;
        }

        public int getPeso() { return peso; }

        @Override
        public String toString() { return rotulo; }

        public static Prioridade de(String texto) {
            if (texto == null) return null;
            switch (texto.trim().toLowerCase()) {
                case "alta":  return ALTA;
                case "media":
                case "média": return MEDIA;
                case "baixa": return BAIXA;
                default:      return null;
            }
        }
    }

    public static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static final Comparator<Musica> POR_NOME =
            (a, b) -> a.nome.compareToIgnoreCase(b.nome);
    public static final Comparator<Musica> POR_DATA =
            (a, b) -> a.data.compareTo(b.data);
    public static final Comparator<Musica> POR_PRIORIDADE =
            (a, b) -> Integer.compare(a.prioridade.getPeso(), b.prioridade.getPeso());

    private final int id;
    private final String nome;
    private final String artista;
    private final LocalDate data;       
    private final Prioridade prioridade;

    public Musica(int id, String nome, String artista, LocalDate data, Prioridade prioridade) {
        this.id = id;
        this.nome = nome;
        this.artista = artista;
        this.data = data;
        this.prioridade = prioridade;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getArtista() { return artista; }
    public LocalDate getData() { return data; }
    public Prioridade getPrioridade() { return prioridade; }

    @Override
    public String toString() {
        return String.format("[%03d] %-28s | %-20s | %s | %s",
                id, nome, artista, data.format(FORMATO_DATA), prioridade);
    }
}
