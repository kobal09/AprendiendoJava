
public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenido(a) a Screen Match");
        System.out.println("Película: Matrix");

        int fehcaDeLanzamiento = 1999;
        boolean incluidoEnPlan = true;
        double notaDeLaPelicula = 8.2;
        double media =(8.2 + 6.0 + 9.0)/ 3;
        System.out.println(media);

        String sinopsis = """
                Matrix en una paradoja
                La mejor película del fin del milenio
                Fue lanzada en: 
                """  + fehcaDeLanzamiento;
        System.out.println(sinopsis);

        int clasificacion = (int) (media / 2);
        System.out.println(clasificacion);
    }
}