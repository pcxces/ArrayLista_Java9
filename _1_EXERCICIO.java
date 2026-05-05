package Lista9_JavaFlowgorithm;

import java.util.Scanner;
import java.util.Arrays;

public class _1_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ns = new int[5];
        for (int i = 0; i < 5; i++) {
            ns[i] = sc.nextInt();
        }
        System.out.println("Os números que você digitou em ordem são:" + Arrays.toString(ns));
    }
}
