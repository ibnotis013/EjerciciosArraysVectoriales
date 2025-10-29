package ejercicio1;

import java.util.Scanner;

public class principal {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("cunatos nombres quieres guardar");
        int numeronombres=sc.nextInt();
        String [] cantidad=new String [numeronombres];
        String nombre;
        int nnom=1;
        System.out.println("introduce los 3 nombres");
        for(int i=0;i< cantidad.length;i++) {
            System.out.println("nombre "+nnom);
            nombre=sc.next();
            cantidad[i]=nombre;
            nnom++;
        }
        for(int i= cantidad.length-1;i>=0 ;i--) {
            System.out.println("posicion "+i+" " + cantidad[i]);

        }
    }
}
