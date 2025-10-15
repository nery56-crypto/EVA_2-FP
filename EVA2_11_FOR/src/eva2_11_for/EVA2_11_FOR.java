
package eva2_11_for;

import java.util.Scanner;

public class EVA2_11_FOR {

   
    public static void main(String[] args) {
        Scanner robot = new Scanner(System.in);
        int rep;
        String mensaje;
        System.out.println("Mensaje a repartir: ");
        mensaje = robot.nextLine();
        System.out.println("Cantidad de repeticiones: ");
        rep = robot.nextInt();
        for(int i = 1; i <= rep; i++)
            System.out.println(mensaje);
        //SOLICITAR DOS NUMEROS AL USUARIO, IMPRIMIR LA LISTA
        //ENTRE DOS NUMEROS
        //-3 Y 3 --> -3 -2 -1 0 1 2 3
        //EN ORDEN INVERSO
        System.out.println("");
        int ini, fin;
        System.out.println("inicio");
        ini = robot.nextInt();
        System.out.println("fin:");
        fin = robot.nextInt();
        for(int i = ini; i <= fin; i++)
         System.out.println(1 + " - ");
          
    }
    
}
