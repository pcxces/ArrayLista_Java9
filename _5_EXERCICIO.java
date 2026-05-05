package Lista9_JavaFlowgorithm;

import java.util.Scanner;

public class _5_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = {1, 2, 3, 4, 5};

        System.out.println("Número na ordem inversa: ");
        for (int i = vetor.length - 1; i >= 0; i--) {
            System.out.println(vetor[i]);
        }
    }
}
