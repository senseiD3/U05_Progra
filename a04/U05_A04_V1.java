package a04;

import java.util.Scanner;

public class U05_A04_V1 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String contraseña = "quagsire";
        System.out.println("Tienes que teclear palabras hasta acertar la contraseña.");
        String intento = "";
        
        while (intento.equals(contraseña) != true){
            intento = sc.nextLine();
            
            if (intento.compareTo(contraseña) > 0){
                System.out.println("Tu palabra es mayor que la contraseña.");
            }   else{
                System.out.println("Tu palabra es menor que la contraseña.");
            }
        }    
        
        System.out.println("CORRECTO, la contraseña era: " + contraseña);
    }
}