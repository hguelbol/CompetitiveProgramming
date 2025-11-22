package Unicontests.CodeforcesBetaRound97;

import java.util.Arrays;
import java.util.Scanner;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        int n= s.nextInt();
        int[] values = new int[n];
        for(int i=0;i<n;i++){
            values[i]= s.nextInt();
        }
        int max = Arrays.stream(values).max().getAsInt();
        Arrays.sort(values);
        if(values[0]==1&&max>=n&&n>1){
            values[n-1]=1;
        }
        else if(values[0]==2){
            values[n-1]=1;
        }
        else if(values[n-1]==1){
            values[n-1]=2;
        }
        else if(n==1&&values[0]==1){
            values[0]=2;
        }
        else{
            values[n-1]=1;
        }
        Arrays.sort(values);

        for(int value:values){
            System.out.print(value+" ");
        }
    }
}