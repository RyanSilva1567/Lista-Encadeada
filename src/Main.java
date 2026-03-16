public class Main {
    public static void main(String[] args) {

        ListaEncadeada<Integer> lista = new ListaEncadeada<>();

        lista.add(10);
        lista.add(20);
        lista.add(30);

        System.out.println("Tamanho da lista: " + lista.size());

        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Elemento na posição " + i + ": " + lista.get(i).valor);
        }

        lista.add(1, 15);
        System.out.println("\nApos inserir 15 na posição 1:");

        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Elemento na posição " + i + ": " + lista.get(i).valor);
        }

        lista.remove(2);
        System.out.println("\nApos remover elemento da posição 2:");

        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Elemento na posição " + i + ": " + lista.get(i).valor);
        }

        System.out.println("\nTamanho final da lista: " + lista.size());
    }
}