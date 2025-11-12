public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenido(a) a Screen Match");
        System.out.println("Película: Matrix");
        int fehcaDeLanzamiento = 1999;
        boolean incluidoEnPlan = true;
        double notaDeLaPelicula = 8.2;
        double media = 7.733333333333333;
        System.out.println(media);
        String sinopsis = "Matrix en una paradoja\nLa mejor película del fin del milenio\nFue lanzada en:\n" + fehcaDeLanzamiento;
        System.out.println(sinopsis);
        int clasificacion = (int)(media / (double)2.0F);
        System.out.println(clasificacion);
    }
}