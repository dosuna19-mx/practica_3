import java.util.ArrayList;

// CLASE CATALOGO
public class Catalogo{
	private ArrayList<Peliculas> pelis;


	// CONSTRUCTOR VACÍO
	public Catalogo(){
		pelis = new ArrayList<>();
	}
	
	
	// METODO PARA AGREGAR PELICULA
	public void agregarPelicula(Peliculas p){
		pelis.add(p);
		System.out.println("Pelicula agregada: " + p.getTituloPelicula());
	}
	

	// METODO PARA REGRESAR CADENA CON INFORMACION DE COMPLETA
	public String getPeliculas(){
		String cadena="";
		for (Peliculas p : pelis){
			cadena += p.toString() + "\n";
		}
		return cadena;
	}

	// METODO PARA BUSCAR PELICULAS POR SU TITULO
	public String buscarPeliculaPorTitulo(String titulo){
		for (Peliculas p : pelis){
			if (p.getTituloPelicula().equalsIgnoreCase(titulo)){
				return p.toString();
			}
		}
		return "No se encontraron coincidencias de: " + titulo;
	}
}