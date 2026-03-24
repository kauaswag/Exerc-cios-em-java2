import java.util.Random;

public class Ex_random {
    public static void main(String[] args) {
        new Ex_random();
    }

    public Ex_random() {
        //Geração aleatória dos itens do vetor:
        float vet[] = new float[10];
        for (int i=0; i < vet.length; i++) {
            vet[i] = geraFloat();
        }
        visualizarVetor(vet);
    }
    public float geraFloat() { //gera numero entre 0,0 e 1,0
        Random rnd = new Random();
        float numero = rnd.nextFloat();
        return (numero * 10);

    }
    public void visualizarVetor(float vetor[]) {
        for (int i=0; i < vetor.length; i++) {
            System.out.println(vetor[i]+ "  ||  ");
        }
        System.out.println();
    }
}
