package a07;

import java.util.Scanner;

public class U05_A07 {
    
    //Este metodo devuelve la frase sin el tabulador
    static String fraseSinTab(String frase){
        int tabPosicion = frase.indexOf('\t');
        String fraseBuena = "";
        
        for (int cont = 0; cont < frase.length(); ++cont){
            if (frase.charAt(cont) != '\t'){
                fraseBuena += frase.charAt(cont);
            }
        }
        return fraseBuena;
    }
    
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        String inicioIdioma = "javalin, javalon "; //no quitar el espacio de la frase
        String finalDialecto = "javalen, len, len";
        char tab = '\t';
        
        System.out.println("Dame una frase: ");
        String frase = sc.nextLine();
        
        //Si la frase empieza por una muletilla continua
        if (frase.startsWith(inicioIdioma + tab) || frase.endsWith(tab + finalDialecto)){
            System.out.println("La frase introducida esta escrita en idioma de Javalandia");
            fraseSinTab(frase);
            
            //Si comienza con la muletilla del inicio va a calcular cuanto mide la muletilla y
            //empezará a imprimir sin esta, si empieza por la del inicio calculo la diferencia
            //entre la frase total y lo que mide la muletilla del final e imprimo hasta esa posicion
            if (fraseSinTab(frase).startsWith(inicioIdioma)){
                int posicion = inicioIdioma.length();
                System.out.println(fraseSinTab(frase).substring(posicion));
            } else{
                int posicion = fraseSinTab(frase).length() - finalDialecto.length();
                System.out.println(fraseSinTab(frase).substring(0, posicion));
            }
            
        } else{
            System.out.println("Nse en que esta escrito el mensaje, pero en el idioma de Javalandia no");
        }
    }
}