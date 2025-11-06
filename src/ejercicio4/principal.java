package ejercicio4;

import java.util.Arrays;

public class principal {
    static void main() {

        String[] jugadores1 = {"cistiano ","benzema ","bale "};
        String[] jugadores2 = {"ozil ","pepe ","ramos "};
        String[] jugadoresfusion =new String[6];
        int iteradora=0;

        for(int i=0; i<jugadoresfusion.length; i++) {
            if (i<jugadores1.length) {
                System.arraycopy(jugadores1,0,jugadoresfusion,0,3);
            }else {
                System.arraycopy(jugadores2, 0, jugadoresfusion, 3, 3);
            }

        }
        System.out.print("Jugadores fusion "+ Arrays.stream(jugadoresfusion).reduce(" ",(a,b)->a+b));



    }
}
