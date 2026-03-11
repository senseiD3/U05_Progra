package a11;

import java.util.Scanner;

public class U05_A11 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una frase"); //"En un lugar de la Mancha"
        String frase = sc.nextLine();
        frase = frase.toLowerCase();
        frase = frase.replace(" ", "");
        
        char fraseLetras[] = frase.toCharArray();
        char letras[] = {'a', 'c', 'd', 'e'};
        
        int total = 0;
        
        System.out.println("Resultado:");
        for (int cont = 0; cont < letras.length; ++cont){
            total = 0;
            for (int i = 0; i < fraseLetras.length; ++i){
                if (letras[cont] == fraseLetras[i]){
                    ++total;
                }
            }
            System.out.println(letras[cont] + ": " + total);
        }
    }
}