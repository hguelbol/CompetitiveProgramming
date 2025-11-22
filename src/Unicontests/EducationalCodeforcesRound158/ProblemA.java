package Unicontests.EducationalCodeforcesRound158;

import java.util.*;

public class ProblemA {
    static int n;
    static int x;


    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for(int j=0;j<t;j++){
            int currentDistance =0;
            n = s.nextInt();
            x = s.nextInt();
            List<Integer> nodes = new ArrayList<>();

            for(int i=0;i<n;i++){
                nodes.add(s.nextInt());
            }
            int maxFuel=0;
            for (int i = 1; i <nodes.size(); i++) {
                currentDistance=nodes.get(i) - nodes.get(i-1);
                maxFuel = Math.max(currentDistance,maxFuel);

            }
            int turnAround =2*(x-nodes.get(n-1));
            System.out.println(Math.max(Math.max(maxFuel,turnAround),nodes.get(0)));


        }

    }

}
