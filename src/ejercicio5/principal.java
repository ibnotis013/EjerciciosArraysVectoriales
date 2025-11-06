package ejercicio5;

public class principal {
    static void main() {

        int[] ferrari ={340 , 3 , 95};
        int[] porsche ={300 , 3 , 100};
        int victoriasferrari=0;
        int victoriasporsche=0;

        for(int i=0;i<ferrari.length;i++) {
            switch(i) {
                case 0:
                    if(ferrari[i]>porsche[i]) {
                        System.out.println("en la velocidad gana ferrari,"+ferrari[i]);
                        victoriasferrari++;
                    }
                    else if (porsche[i]>ferrari[i]) {
                        System.out.println("velocidad gana porsche,"+porsche[i]);
                        victoriasporsche++;
                    }
                    else{
                        System.out.println("velocidad empate"+ferrari[i]);
                    }
                    break;
                case 1:
                    if(ferrari[i]>porsche[i]) {
                        System.out.println("aceleracion gana ferrari,"+ferrari[i]);
                        victoriasferrari++;
                    }
                    else if (porsche[i]>ferrari[i]) {
                        System.out.println("aceleraciongana porsche,"+porsche[i]);
                        victoriasporsche++;
                    }
                    else{
                        System.out.println("aceleracion empate"+ferrari[i]);
                    }
                    break;
                case 2:
                    if(ferrari[i]>porsche[i]) {
                        System.out.println("en manejo gana ferrari,"+ferrari[i]);
                        victoriasferrari++;
                    }
                    else if (porsche[i]>ferrari[i]) {
                        System.out.println(" manejo  gana porsche," +porsche[i]);
                        victoriasporsche++;
                    }
                    else{
                        System.out.println("manejo  empate "+ferrari[i]);
                    }
                    break;
            }


        }
        System.out.println("resultado final");
        System.out.println("victorias ferrari "+victoriasferrari);
        System.out.println("victoriasporsche "+victoriasporsche);
        System.out.println("empates "+(3-(victoriasferrari+victoriasporsche)));
        if(victoriasferrari>victoriasporsche){
            System.out.println("la victoria se la lleva ferrari");
        } else if (victoriasporsche>victoriasferrari) {
            System.out.println("la victoria se la lleva porsche");

        }else {
            System.out.println("!!es un empate tecnico");
        }
    }
}
