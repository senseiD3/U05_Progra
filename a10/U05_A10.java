package a10;

import java.util.Scanner;

public class U05_A10 {
    static boolean anagrama (String primera, String segunda){
        boolean resultado = true;
        char pri[] = primera.toCharArray();
        int cont = 0;
        
        while(resultado == false || cont == pri.length){
            if (segunda.indexOf(pri[cont]) == -1){
                resultado = false;
            }
            ++cont;
        }
        
        return resultado;
    }
    
    static public void main (String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Dame dos palabras");
        String primera = sc.nextLine();
        String segunda = sc.nextLine();
        
        if (primera.length() == segunda.length()){
            System.out.println("Son un anagrama: " + anagrama(primera, segunda));
        }    else{
            System.out.println("No son un anagrama porque no tienen la misma longitud");
        }
    }
}
