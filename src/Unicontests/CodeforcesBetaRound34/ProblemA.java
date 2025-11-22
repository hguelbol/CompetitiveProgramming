package Unicontests.CodeforcesBetaRound34;

import java.util.Scanner;

public class ProblemA {
    public static int calcDistance(int a, int b) {
        return Math.abs(a - b);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] input = new int[n];
        for (int i = 0; i < n; i++) {
            input[i] = s.nextInt();
        }

        int posMinA = 1;
        int posMinB = n;
        int currentMin = calcDistance(input[0], input[n - 1]);

        for (int j = 0; j < n - 1; j++) {
            int temp = calcDistance(input[j], input[j + 1]);

            if (temp < currentMin) {
                currentMin = temp;
                posMinA = j + 1;
                posMinB = j + 2;
            }
        }

        System.out.println(posMinA + " " + posMinB);
    }
}