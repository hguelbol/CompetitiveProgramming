package Livecontests.CodeforcesRound909;

import java.util.Scanner;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int turn=0;
        String message="";
        for (int i=0;i<n; i++){
            turn= s.nextInt();
            if(turn%3==0&&turn>=1){
                message="Second";
            }
            else{
                message="First";
            }
            System.out.println(message);
        }

    }
}
