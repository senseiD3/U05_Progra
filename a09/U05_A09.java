package a09;

import java.util.Scanner;

public class U05_A09 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una frase"); //"la ruta nos aporto otro paso natural"
        String frase = sc.nextLine();
        String fraseReves = "";
        String inicio = "";
        
        frase = frase.toLowerCase();
        frase = frase.replace(" ", "");
        
        int largo = frase.length();
        
        if (largo%2 == 0){
            inicio = frase.substring(0, largo/2);
            for (int cont = largo; cont > largo/2; --cont){
                fraseReves += frase.charAt(cont - 1);
            }
        } else{
            inicio = frase.substring(0, largo/2 - 1);
            for (int cont = largo; cont > largo/2 + 1; --cont){
                fraseReves += frase.charAt(cont - 1);
            }
            System.out.println(fraseReves);
        }
        
        if (inicio.equals(fraseReves)){
            System.out.println("Es una frase palindroma");
        } else{
            System.out.println("No es una frase palindroma");
        }
    }
}
