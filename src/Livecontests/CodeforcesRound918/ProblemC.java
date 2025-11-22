package Livecontests.CodeforcesRound918;

import java.util.*;

public class ProblemC {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for (int i = 0; i < t; i++) {
            int num = s.nextInt();
            long sum = 0;
            for (int j = 0; j < num; j++) {
                sum += s.nextInt();
            }
            long sqrtVal = (int) Math.sqrt(sum);
            if (sqrtVal*sqrtVal==sum) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}