package a08;

import java.util.Scanner;

public class U05_A08 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame palabras, cuando quieras terminar ponme un fin");
        String palabra = "";
        String frase = "";
        
        do{
            palabra = sc.nextLine();
            palabra = palabra.toLowerCase();
            frase += palabra + " ";
        } while(palabra.indexOf("fin") == -1);
        
        System.out.print(frase);
    }
}
