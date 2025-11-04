package ejercicio2;

public class principal {
    static void main() {
        int[] puntuacion= {6500,2500,5000,3400,1500,8000};
        int max=puntuacion[0];
        int min=puntuacion[0];

        for (int i=0;i<puntuacion.length;i++) {
            if (puntuacion[i]>max){
                max=puntuacion[i];
            }else if (puntuacion[i]<min) {
                min=puntuacion[i];
            }
        }
        System.out.println("la puntucaion maxima es "+max);
        System.out.println("la puntuacion minima es "+min);
    }
}
