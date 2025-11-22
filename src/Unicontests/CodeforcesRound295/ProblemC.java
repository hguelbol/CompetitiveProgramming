package Unicontests.CodeforcesRound295;

import java.util.Scanner;

public class ProblemC {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        long n= s.nextInt();
        long m= s.nextInt();
        s.close();
        int push = 0;
        //using
        while(m>n){
            if(m%2==1){
                m++;
            }
            else {
                m=m/2;

            }
            push++;
        }
        //System.out.println(n);
        //System.out.println(m);
        System.out.println(push+Math.abs(n-m));
    }
}
