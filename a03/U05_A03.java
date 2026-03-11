package a03;

import java.util.Scanner;

public class U05_A03 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una frase");
        String frase = sc.nextLine();
        
        for (int cont = frase.length()-1; cont > -1; --cont){
            char letra = frase.charAt(cont);
            System.out.print(letra);
        }
    }
}