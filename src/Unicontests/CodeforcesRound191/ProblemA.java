package Unicontests.CodeforcesRound191;

import java.util.Scanner;

public class ProblemA {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] seq = new int[n];

        for (int i = 0; i < n; i++) {
            seq[i] = scanner.nextInt();
        }
        int maximalNumber = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                count=0;
                for (int k = 0; k < seq.length; k++) {
                    if (i <= k && k <= j) {
                        count = count + (1 - seq[k]);
                    } else {
                        count = count + seq[k];
                    }
                }
                maximalNumber = Math.max(maximalNumber, count);
            }
        }

        System.out.println(maximalNumber);
    }
}

