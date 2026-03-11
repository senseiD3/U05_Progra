package a05;

import java.util.Scanner;

public class U05_A05 {
    static boolean esVocal(char letra){
        boolean resultado = false;
        letra = Character.toLowerCase(letra);
        
        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
            resultado = true;
        }
        
        return resultado;
    }
    
    static public void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame tu nombre completo");
        String nombre = sc.nextLine();
        String sinVocales = "";
        
        for (int cont = 0; cont < nombre.length(); ++cont){            
            if (esVocal(nombre.charAt(cont)) == false){ //!esVocal(nombre.charAt(cont))
                sinVocales += nombre.charAt(cont);
            } 
        }
        
        System.out.println(sinVocales);
    }
}
