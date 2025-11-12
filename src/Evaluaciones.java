import java.util.Scanner;

public class Evaluaciones {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota = 0;
        double mediaEvaluaciones = 0;
        String pelicula = "Matrix";
        double totalEvaluaciones = 0;

        while (nota != -1){
            System.out.println("Escribe la nota que le darias a la " + pelicula);
            nota = teclado.nextDouble();
            if (nota != -1){
                mediaEvaluaciones += nota;
                totalEvaluaciones++;
            }
        }

        System.out.println("El promedio de evaluaciones para la pelicula " + pelicula + " es de " + (mediaEvaluaciones / 3));
    }
}
