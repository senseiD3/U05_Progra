package a02;

import java.util.Scanner;

public class U05_A02 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una frase: ");
        String frase = sc.nextLine();
        int total = 0;
        
        for (int cont = 0; cont < frase.length(); ++cont){
            char letra = frase.charAt(cont);
            
            if (Character.isSpaceChar(letra) == true){
                ++total;
            }
        }
        
        System.out.println("En total hay " + total + " espacios");
    }
}
