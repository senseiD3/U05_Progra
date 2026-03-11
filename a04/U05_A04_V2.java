package a04;

import java.util.Scanner;

public class U05_A04_V2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String contraseña = "bellsprout";
        System.out.println("Tienes que teclear palabras hasta acertar la contraseña.");
        System.out.println("Si fallas se te dará una pista.");
        String intento = "";
        
        do{
            int cont = 0;
            char pista = ' ';
            intento = sc.nextLine();
            
            while (cont < contraseña.length()){
                
                if (intento.charAt(cont) == contraseña.charAt(cont)){
                    pista = intento.charAt(cont);
                    ++cont;
                } else{
                    pista = '*';
                    ++cont;
                }
                
                System.out.print(pista);
            }
        } while (intento.equals(contraseña) != true);
        
        System.out.println("ACERTASTE, la contraseña era: " + contraseña);
    }
} 
