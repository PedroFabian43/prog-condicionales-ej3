import java.util.Scanner;

public class Validacion {
    public static void main(String[] args){

        final String MSG_VOCAL= "Es una vocal";
        final String MSG_CONSONANTE= "Es una consonante";
        final String MSG_RESTO= "\sno es un caracter valido";

        final String PETICION_LETRA = "Dime un caracter: ";

        final char VOCAL_A = 'a';
        final char VOCAL_E = 'e';
        final char VOCAL_I = 'i';
        final char VOCAL_O = 'o';
        final char VOCAL_U = 'u';

        final char CONS_Z = 'z';

        char letra;
        String cadenaLeida;
        String msg = "";

        Scanner sc = new Scanner(System.in);
        
        System.out.print(PETICION_LETRA);
        cadenaLeida = sc.nextLine().toLowerCase();
        letra = cadenaLeida.charAt(0);

        switch(letra){
            case VOCAL_A -> msg = MSG_VOCAL;
            case VOCAL_E -> msg = MSG_VOCAL;
            case VOCAL_I -> msg = MSG_VOCAL;
            case VOCAL_O -> msg = MSG_VOCAL;
            case VOCAL_U -> msg = MSG_VOCAL;
            
            default -> {
                if (letra > VOCAL_A && letra <= CONS_Z){
                    msg = MSG_CONSONANTE;
                }
                else {
                    msg = letra + MSG_RESTO;
                } 
            }
        }

        System.out.println(msg);

        sc.close();
    }
}
