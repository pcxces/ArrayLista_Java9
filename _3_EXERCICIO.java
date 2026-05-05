package Lista9_JavaFlowgorithm;

import java.util.Arrays;
import java.util.Scanner;

public class _3_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ns = new int[5];

        for (int i = 0; i < ns.length; i++) {
            System.out.println("Informe o " +(i + 1)+ "° número: ");
            ns[i] = sc.nextInt();
        }
        int maior = ns[0];
        int menor = ns[0];

        for (int i = 1; i < ns.length; i++) {
            if (ns[i] > maior) {
                maior = ns[i];
            }
           else if (ns[i] < menor) {
                menor = ns[i];
            }
        }
        System.out.println("O número maior é o: " + maior);
        System.out.println("O número menor é o: " + menor);

        sc.close();
    }
}
