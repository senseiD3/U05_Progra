package a01;

import java.util.Scanner;

public class U05_A01 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String frase1 = sc.nextLine();
        String frase2 = sc.nextLine();
        String resultado = frase1.length() > frase2.length() ? "La frase 1 es más larga" : "La frase 2 es más larga";
        System.out.println(resultado);
    }
}
