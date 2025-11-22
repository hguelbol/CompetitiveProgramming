package Livecontests.CodeforcesRound944;

import java.util.*;

public class ProblemB {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for (int i = 0; i < t; i++) {
            String a = s.next();
            char[] b = a.toCharArray();
            for (int j = 0; j < b.length-1; j++) {
                if (b[j] != b[j+1]) {
                    char temp = b[j];
                    b[j] = b[j+1];
                    b[j+1] = temp;
                    break;
                }
            }
            System.out.println(new String(b).equals(a) ? "NO" : "YES \n"+ new String(b));
        }
    }
}