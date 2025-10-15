
package eva2_10_for;

public class EVA2_10_FOR {

    public static void main(String[] args) {
     //IMPRIMIR DEL 1 AL 20
     for(int i = 1; i <= 20; i++){
         System.out.print(i + " - ");
         //IMPRIMIR AL REVES(20 AL 1)
     }
          for(int i = 20; i >= 1; i--){
         System.out.println(i + " - ");
    }
    //IMPRIMIR LOS PARES DE 0 A 100
    //0-2-4-6-8...
    //+=, -=, *=, 
    for(int i = 0; 1 <= 100; i+=2)
       System.out.print(i + " - ");
    //IMPRIMAN EN ORDEN INVERSO
        System.out.println("");
    for(int i = 0; 1 >= 100; i-=2)
        System.out.print(i + " - ");
}

}