package Unicontests.CoderStrike2014Finals;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProblemB {
    static String mirrorableCharacters = "AHIMOTUVWXY";

    public static List<Character> tokenize(){
        List<Character> mirrorableTokens = new ArrayList<>();
        for(int i=0;i<mirrorableCharacters.length();i++){
            mirrorableTokens.add(mirrorableCharacters.charAt(i));
        }
        return mirrorableTokens;
    }
    public static boolean isMirrorable(char c,List<Character> mirrorableTokens){
        for(char c1: mirrorableTokens){
            if(c1==c){
                return true;
            }
        }
        return false;
    }
    public static boolean containsOnlyMirrorableTokens(String mirrorName, List<Character> mirrorableTokens){
        for(int i=0; i<mirrorName.length();i++){
            if(!isMirrorable(mirrorName.charAt(i), mirrorableTokens)){
                return false;
            }

        } return true;
    }

    public static boolean isSameFromFrontToBack(String mirrorName){
        String reverse= new StringBuilder(mirrorName).reverse().toString();
        for(int i=0;i<mirrorName.length()/2;i++){
            if(!(reverse.charAt(i)==mirrorName.charAt(i))){
                return false;
            }
        }
        return true;
    }

    public static void returnMessage(String mirrorName){
        boolean returnMessageStatus = false;
        if (containsOnlyMirrorableTokens(mirrorName, tokenize()) == true) {
            returnMessageStatus= isSameFromFrontToBack(mirrorName);
        }

        if(returnMessageStatus==true){
            System.out.print("YES");
        }
        else{
            System.out.print("NO");
        }

    }
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        String mirrorName = scanner.nextLine();
        returnMessage(mirrorName);

    }
}
