import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    private static final Scanner in = new Scanner(System.in);
    private static final PilhaMusicas pilha = new PilhaMusicas();
    private static int proximoId = 1;

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            System.out.println();
            switch (opcao) {
                case 1: inserirMusica(); break;
                case 2: tocarProxima(); break;
                case 3: removerPorId(); break;
                case 4: listarTodas(); break;
                case 5: exibirOrdenadas(); break;
                case 6: aplicarOrdenacao(); break;
                case 7: carregarExemplos(); break;
                case 0: System.out.println("Encerrando o player. Até logo!"); break;
                default: System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("========== FILA DE REPRODUÇÃO ==========");
        System.out.println("1 - Adicionar música à fila (push)");
        System.out.println("2 - Tocar próxima música (pop)");
        System.out.println("3 - Remover música por ID");
        System.out.println("4 - Listar fila (topo -> base)");
        System.out.println("5 - Exibir fila ordenada (Insertion Sort)");
        System.out.println("6 - Reorganizar a fila usando um critério");
        System.out.println("7 - Carregar músicas de exemplo");
        System.out.println("0 - Sair");
        System.out.println("=========================================");
    }


    private static void inserirMusica() {
        System.out.println("--- Nova música ---");
        String nome = lerTexto("Nome da música: ");
        String artista = lerTexto("Artista: ");
        LocalDate data = lerData("Data de lançamento (dd/mm/aaaa): ");
        Musica.Prioridade prioridade = lerPrioridade();

        Musica m = new Musica(proximoId++, nome, artista, data, prioridade);
        pilha.push(m);
        System.out.println("Adicionada ao topo da fila: " + m);
    }

    private static void tocarProxima() {
        Musica m = pilha.pop();
        if (m == null) {
            System.out.println("A fila está vazia.");
        } else {
            System.out.println("▶ Tocando agora: " + m);
            System.out.println("(removida da fila)");
        }
    }

    private static void removerPorId() {
        if (pilha.estaVazia()) {
            System.out.println("A fila está vazia.");
            return;
        }
        int id = lerInteiro("ID da música a remover: ");
        Musica m = pilha.removerPorId(id);
        System.out.println(m == null ? "Nenhuma música com esse ID." : "Removida: " + m);
    }

    private static void listarTodas() {
        if (pilha.estaVazia()) {
            System.out.println("A fila está vazia.");
            return;
        }
        System.out.println("Fila atual (a primeira é a próxima a tocar):");
        imprimir(pilha.paraVetor());
    }

    private static void exibirOrdenadas() {
        if (pilha.estaVazia()) {
            System.out.println("A fila está vazia.");
            return;
        }
        Comparator<Musica> criterio = escolherCriterio();
        if (criterio == null) return;

        Musica[] copia = pilha.paraVetor();       // cópia: a pilha original não muda
        InsertionSort.ordenar(copia, criterio);
        System.out.println("Fila ordenada (a pilha original não foi alterada):");
        imprimir(copia);
    }

    private static void aplicarOrdenacao() {
        if (pilha.estaVazia()) {
            System.out.println("A fila está vazia.");
            return;
        }
        Comparator<Musica> criterio = escolherCriterio();
        if (criterio == null) return;

        Musica[] v = pilha.paraVetor();
        InsertionSort.ordenar(v, criterio);

        pilha.limpar();
        for (int i = v.length - 1; i >= 0; i--) {
            pilha.push(v[i]);
        }
        System.out.println("Fila reorganizada. Nova ordem de reprodução:");
        imprimir(pilha.paraVetor());
    }

    private static void carregarExemplos() {
        pilha.push(new Musica(proximoId++, "Bohemian Rhapsody", "Queen",
                LocalDate.of(1975, 10, 31), Musica.Prioridade.ALTA));
        pilha.push(new Musica(proximoId++, "Evidências", "Chitãozinho & Xororó",
                LocalDate.of(1990, 5, 10), Musica.Prioridade.MEDIA));
        pilha.push(new Musica(proximoId++, "Asa Branca", "Luiz Gonzaga",
                LocalDate.of(1947, 3, 3), Musica.Prioridade.BAIXA));
        pilha.push(new Musica(proximoId++, "Blinding Lights", "The Weeknd",
                LocalDate.of(2019, 11, 29), Musica.Prioridade.ALTA));
        pilha.push(new Musica(proximoId++, "Garota de Ipanema", "Tom Jobim",
                LocalDate.of(1962, 8, 2), Musica.Prioridade.MEDIA));
        System.out.println("5 músicas de exemplo adicionadas à fila.");
    }


    private static Comparator<Musica> escolherCriterio() {
        System.out.println("Ordenar por:");
        System.out.println("1 - Nome (A-Z)");
        System.out.println("2 - Data de lançamento (mais antiga primeiro)");
        System.out.println("3 - Prioridade (alta -> baixa)");
        int op = lerInteiro("Critério: ");
        switch (op) {
            case 1: return Musica.POR_NOME;
            case 2: return Musica.POR_DATA;
            case 3: return Musica.POR_PRIORIDADE;
            default:
                System.out.println("Critério inválido.");
                return null;
        }
    }

    private static void imprimir(Musica[] v) {
        System.out.println(String.format("%-5s %-28s | %-20s | %-10s | %s",
                "ID", "Nome", "Artista", "Lançamento", "Prioridade"));
        System.out.println("-".repeat(86));
        for (Musica m : v) {
            System.out.println(m);
        }
    }

    private static String lerTexto(String msg) {
        while (true) {
            System.out.print(msg);
            String s = in.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("O campo não pode ficar vazio.");
        }
    }

    private static int lerInteiro(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static LocalDate lerData(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return LocalDate.parse(in.nextLine().trim(), Musica.FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/mm/aaaa (ex.: 25/12/2020).");
            }
        }
    }

    private static Musica.Prioridade lerPrioridade() {
        while (true) {
            System.out.print("Prioridade (alta, média ou baixa): ");
            Musica.Prioridade p = Musica.Prioridade.de(in.nextLine());
            if (p != null) return p;
            System.out.println("Prioridade inválida.");
        }
    }
}
