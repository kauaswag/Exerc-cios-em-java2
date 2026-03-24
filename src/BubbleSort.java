public class BubbleSort {
    public static void main(String[] args) {
        int[] numeros = {5, 3, 8, 4, 2};
        System.out.println("Antes da ordenação:");
        visualizarVetor(numeros);

        bubbleSort(numeros);

        System.out.println("\nDepois da ordenação:");
        visualizarVetor(numeros);
    }

    public static void visualizarVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + "  ||  ");
        }
        System.out.println();
    }

    public static void bubbleSort(int[] numeros) {
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1; j++) {
                System.out.println("\nInteração " + i + " : " + j);
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
                visualizarVetor(numeros);
            }
        }
    }
}
