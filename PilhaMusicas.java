
public class PilhaMusicas {

    private static class No {
        Musica musica;
        No abaixo;

        No(Musica musica, No abaixo) {
            this.musica = musica;
            this.abaixo = abaixo;
        }
    }

    private No topo;
    private int tamanho;

    public void push(Musica m) {
        topo = new No(m, topo);
        tamanho++;
    }

    public Musica pop() {
        if (estaVazia()) return null;
        Musica m = topo.musica;
        topo = topo.abaixo;
        tamanho--;
        return m;
    }

    public Musica peek() {
        return estaVazia() ? null : topo.musica;
    }

    public boolean estaVazia() { return topo == null; }

    public int tamanho() { return tamanho; }

    public Musica removerPorId(int id) {
        PilhaMusicas aux = new PilhaMusicas();
        Musica removida = null;

        while (!estaVazia()) {
            Musica m = pop();
            if (m.getId() == id) {
                removida = m;
                break;
            }
            aux.push(m);
        }
        while (!aux.estaVazia()) {
            push(aux.pop());
        }
        return removida;
    }

    public Musica[] paraVetor() {
        Musica[] v = new Musica[tamanho];
        No atual = topo;
        int i = 0;
        while (atual != null) {
            v[i++] = atual.musica;
            atual = atual.abaixo;
        }
        return v;
    }

    public void limpar() {
        topo = null;
        tamanho = 0;
    }
}
