package Livecontests.CodeforcesRound944;

import java.util.*;

public class ProblemC {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for (int i = 0; i < t; i++) {
            int[] a = new int[2];
            int[] b = new int[2];

            a[0] = s.nextInt();
            a[1] = s.nextInt();
            b[0] = s.nextInt();
            b[1] = s.nextInt();

            if (a[0] > a[1]) {
                int temp = a[0];
                a[0] = a[1];
                a[1] = temp;
            }

            if ((b[0] > a[0] && b[0] < a[1]) && (b[1] > a[0] && b[1] < a[1])) {
                System.out.println("NO");
            } else if (b[0] > a[0] && b[0] < a[1]) {
                System.out.println("YES");
            }
            else if (b[1] > a[0] && b[1] < a[1]) {
                System.out.println("YES");
            }

            else {
                System.out.println("NO");
            }
        }
    }
}