import java.util.Scanner;

public class Evaluaciones {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota = (double)0.0F;
        double mediaEvaluaciones = (double)0.0F;
        String pelicula = "Matrix";
        double totalEvaluaciones = (double)0.0F;

        while(nota != (double)-1.0F) {
            System.out.println("Escribe la nota que le darias a la " + pelicula);
            nota = teclado.nextDouble();
            if (nota != (double)-1.0F) {
                mediaEvaluaciones += nota;
                ++totalEvaluaciones;
            }
        }

        System.out.println("El promedio de evaluaciones para la pelicula " + pelicula + " es de " + mediaEvaluaciones / (double)3.0F);
    }
}
