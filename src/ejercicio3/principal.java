package ejercicio3;

import java.util.Scanner;

public class principal {
    static void main() {
        String[] catalogo={"elclubdelalucha","elclubdelospoetasmuertos","elindomablewillhunting","elabogadodeldiablo","se7ven"};
        Scanner sc=new Scanner(System.in);
        System.out.println("que pelicula quieres buscar?");
        String nombre=sc.next();
        int i=0;
        boolean detectada=true;
        while(detectada) {
        if(nombre.equalsIgnoreCase(catalogo[i])) {
        System.out.println("si! la pelicula "+nombre+" se encuentra en nuestro catalogo");
        detectada=false;
        }

        i++;
            if ((i==catalogo.length)&&(detectada==true)) {
            System.out.println("la pelicula no esta en el catalogo");
            detectada=false;
        }
        }
    }
}
