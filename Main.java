public class Main {
    public static void main(String[] args) {

        // CREACION DE OBJETOS
        Peliculas p1 = new Peliculas("Titanic", "James Cameron", 1997, "Drama", 192);
        Peliculas p2 = new Peliculas("Transformers", "Christopher Nolan", 2006, "Ciencia Ficcion", 202);
        Peliculas p3 = new Peliculas("Fast & Furious", "Tom Cristhan Nolan", 2001, "Accion", 193);

        // CREACION DEL CATALOGO
	Catalogo miCatalogo = new Catalogo();
        	// AGREGAR PELICULAS AL CATALOGO

        miCatalogo.agregarPelicula(p1);
        miCatalogo.agregarPelicula(p2);
        miCatalogo.agregarPelicula(p3);

        // MOSTRAR INFORMACION COMPLETA DEL CATALOGO
        System.out.println("\n=== Información completa del catálogo ===");
        System.out.println(miCatalogo.getPeliculas());

        // BUSCAR POR TITULO
        String tituloBusqueda = "Transformers";
        System.out.println("\n=== Resultado de búsqueda para: " + tituloBusqueda + " ===");
        System.out.println(miCatalogo.buscarPeliculaPorTitulo(tituloBusqueda));

        // BUSQUEDA INEXISTENTE
        String tituloNoExistente = "The Nox";
        System.out.println("\n=== Resultado de búsqueda para: " + tituloNoExistente + " ===");
        System.out.println(miCatalogo.buscarPeliculaPorTitulo(tituloNoExistente));
    }
}
