public class ListaEncadeada<T> {

    public class Nodo {
        public T valor;
        public Nodo prox;

        public Nodo(T valor) {
            this.valor = valor;
            this.prox = null;
        }
    }

    private Nodo primeiro;
    private int tamanho;

    public ListaEncadeada() {
        this.primeiro = null;
        this.tamanho = 0;
    }

    public int size() {
        return this.tamanho;
    }

    //add no final
    public void add(T elemento) {
        Nodo novo = new Nodo(elemento);

        if (primeiro == null) {
            primeiro = novo;
        } else {
            Nodo atual = primeiro;
            while (atual.prox != null) {
                atual = atual.prox;
            }
            atual.prox = novo;
        }

        tamanho++;
    }

    //retorna o nodo no indicie
    public Nodo get(int index) {

        if (index < 0 || index >= tamanho) {
            return null;
        }

        Nodo atual = primeiro;

        for (int i = 0; i < index; i++) {
            atual = atual.prox;
        }

        return atual;
    }

    //adiciona na posisao que quiser
    public void add(int index, T elemento) {

        if (index < 0 || index > tamanho) {
            throw new IndexOutOfBoundsException();
        }

        Nodo novo = new Nodo(elemento);

        if (index == 0) {
            novo.prox = primeiro;
            primeiro = novo;
        } else {
            Nodo anterior = get(index - 1);
            novo.prox = anterior.prox;
            anterior.prox = novo;
        }

        tamanho++;
    }

    //remove por indice
    public void remove(int index) {

        if (index < 0 || index >= tamanho) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            primeiro = primeiro.prox;
        } else {
            Nodo anterior = get(index - 1);
            anterior.prox = anterior.prox.prox;
        }

        tamanho--;
    }
}