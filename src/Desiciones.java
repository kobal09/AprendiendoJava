public class Desiciones {
    public static void main(String[] args) {
        int fehcaDeLanzamiento = 1999;
        boolean incluidoEnPlan = true;
        double notaDeLaPelicula = 8.2;
        String tipoPlan = "plus";
        //codigo de prueba de operadores relacionales
        if (fehcaDeLanzamiento >= 2022){
            System.out.println("Películas más populares");
        }else {
            System.out.println("Películas retro, que aún vale la pena ver");
        }

        if (incluidoEnPlan && tipoPlan.equals("plus")){
            System.out.println("Disfrute de su pelicula");
        }else {
            System.out.println("Película no disponible para su plan actual");
        }
    }
}
