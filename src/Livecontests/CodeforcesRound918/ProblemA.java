package Livecontests.CodeforcesRound918;

import java.util.*;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for(int i=0;i<t;i++){
            int a = s.nextInt();
            int b = s.nextInt();
            int c = s.nextInt();
            if(a==b){
                System.out.println(c);
            }
            if(b==c){
                System.out.println(a);
            }
            if(a==c){
                System.out.println(b);
            }
        }

    }
}
