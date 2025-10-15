
package eva2_2_switch;

import java.util.Scanner;

public class EVA2_2_SWITCH {

    public static void main(String[] args) {
    //SWITCH --> OPCION MULTIPLE
    Scanner robot = new Scanner(System.in);
    int dia;
        System.out.println("Dia de la semana en numero (1-7): ");
        dia = robot.nextInt();
       //if (dia == 1){
       //System.out.println("lunes");
       //}else if(dia == 2){
       //System.out.println("Martes");
       
     
       switch(dia){//OPCIONES CASOS
           case 1:
               System.out.println("Lunes");
               break;//fin de caso y del switch
           case 2:
               System.out.println("Martes");
               break;//fin de caso y del switch
           case 3:
               System.out.println("Miercoles");
               break;//fin de caso y del switch
           case 4:
               System.out.println("Jueves");
               break;//fin de caso y del switch
           case 5:
               System.out.println("Viernes");
               break;//fin de caso y del switch
           case 6:
               System.out.println("Sabado");
               break;//fin de caso y del switch
           case 7:
               System.out.println("Domingo");
               break;//fin de caso y del switch
           default:
               System.out.println("NUMERO INCORRECTO");
           
       }
    }
    
}
