import java.util.Scanner;

public class Lectura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Escribe el nombre de tu película favorita: ");
        String pelicula = teclado.nextLine();
        System.out.println("ahora escirbe la fecha de lanzamiento: ");
        int fechaDeLanzamiento = teclado.nextInt();
        System.out.println("Por último, dinos que nota le das a la película: ");
        Double nota = teclado.nextDouble();

        System.out.println("Película: " + pelicula);
        System.out.println("Fecha de Lanzamiento: " + fechaDeLanzamiento);
        System.out.println("Nota Calificativa: " + nota);

    }
}
