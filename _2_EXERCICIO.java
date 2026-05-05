package lista9_flowgorithm;

import java.util.Arrays;
import java.util.Scanner;

public class _2_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[5];
        int soma =0;
        System.out.println("Digite numeros para soma");
        for (int i = 0 ;i<5; i++){n [i]=sc.nextInt();
            soma+=n[i];}
        System.out.println(Arrays.toString(n));
        System.out.println(soma);
    }
}
