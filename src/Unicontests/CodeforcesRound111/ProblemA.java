package Unicontests.CodeforcesRound111;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProblemA {
    public static int amountOfCoins(List<Integer> values){
        values.sort(Comparator.reverseOrder());
        int myCoins=0;
        int myBalance=0;
        int friendBalance=0;
        for(int i=0;i<values.size();i++){
            myBalance=myBalance+values.get(i);
            friendBalance=values.subList(i + 1, values.size()).stream().mapToInt(Integer::intValue).sum();
            myCoins=myCoins+1;
            if(myBalance>friendBalance){
                break;
            }
        }
        return myCoins;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int amountOfCoins= scanner.nextInt();
        List<Integer> values = new ArrayList<>();
        for(int i=0;i<amountOfCoins;i++){
            values.add(scanner.nextInt());
        }

        System.out.print(amountOfCoins(values));

    }
}