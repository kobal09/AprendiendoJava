import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota = 0;
        double mediaEvaluaciones = 0;
        String pelicula = "Matrix";

        for (int i = 0; i < 3; i++) {
            System.out.println("Escribe la nota que le darias a la " + pelicula);
            nota = teclado.nextDouble();
            mediaEvaluaciones += nota;
            System.out.println("La nota numero " + (i+1) + " es: " + nota + "puntos.");
        }

        System.out.println("El promedio de evaluaciones para la pelicula " + pelicula + " es de " + (mediaEvaluaciones / 3));
    }
}
