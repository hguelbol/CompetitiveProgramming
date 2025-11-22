package Unicontests.CodeforcesRound881;

import java.util.Scanner;

public class ProblemC {
    public static long calc(long n){
        long result = n;
        while(n>1){
            result+=n/2;
            n=n/2;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        long[] testcases = new long[t];
        for(int i=0;i<t;i++){
            testcases[i]=s.nextLong();
        }
        s.close();
        for (int j=0;j<t;j++) {
            System.out.println(calc(testcases[j]));
        }
    }
}