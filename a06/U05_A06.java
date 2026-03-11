package a06;

import java.util.Scanner;

public class U05_A06 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una frase: ");
        //pablito clavo un clavito, ¿que clavito clavo pablito? pablito clavo un clavito en la calva de un calvito
        String frase = sc.nextLine();
        System.out.println("Dame una palabra: ");
        //clavo
        String palabra = sc.nextLine();
        
        int inicio = 0;
        int total = 0;
        
        //el inicio avanza lo que mide la palabra y vuelve a realizar el bucle con una nueva posicion
        while ((inicio = frase.indexOf(palabra, inicio)) != -1){
            ++total;
            inicio += palabra.length();
        }
        
        System.out.println(total);
    }
}