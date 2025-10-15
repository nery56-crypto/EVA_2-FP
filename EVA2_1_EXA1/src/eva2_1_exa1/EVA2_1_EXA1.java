
package eva2_1_exa1;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class EVA2_1_EXA1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int natacion, ciclismo,carrera;
        int tiempototal;
        Scanner robot = new Scanner(System.in);
        System.out.println("Tiempo en natacion: ");
        natacion = robot.nextInt();
        System.out.println("Tiempo en ciclismo: ");
        ciclismo = robot.nextInt();
        System.out.println("Tiempo en carrera: ");
        carrera = robot.nextInt();
        tiempototal = natacion + ciclismo + carrera;
        if((tiempototal < 120) && ((natacion < 60) && (ciclismo < 60) && (carrera < 60)))
            System.out.println("EXCELENTE");
        else if((tiempototal < 150) ||  ((natacion < 150) || (ciclismo < 150) ||))
    }
    
}
