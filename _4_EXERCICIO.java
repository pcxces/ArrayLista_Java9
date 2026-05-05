package Lista9_JavaFlowgorithm;

import java.util.Scanner;

public class _4_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        System.out.println("Informe um número: ");
        int num = sc.nextInt();

        boolean encontrado = false;
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == num) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("O número é um vetor");
        } else {
            System.out.println("O número NÃO é um vetor");
        }
    }
}
