// CLASE PELICULA
public class Peliculas {
	// Atributo de la clase pelicula
	private String tituloPelicula;
	private String director;
	private int anioEstreno;
	private String genero;
	private int duracionMin;
	
    	// CONSTRUCTOR INICIALIZADO
   	public Peliculas(String tituloPelicula, String director, int anioEstreno, String genero, int duracionMin) {
        	this.tituloPelicula = tituloPelicula;
		this.director = director;
        	this.anioEstreno = anioEstreno;
		this.genero = genero;
		this.duracionMin = duracionMin;
    	}

	// METODO PARA RECOLECTAR TODA LA INFORMACION
	public String getInformacion(){
		return "Titulo: " + tituloPelicula + "\nDirector: " + director + "\nAño de estreno: " + anioEstreno + "\nGénero: " + genero + "\nDuración: " 		+ duracionMin + " minutos.";
	}
	
	// METODO PARA SABER SI ES CLASICA LA PELICULA
	public boolean esClasica(){
		int anioActual = 2025;
		return (anioActual - anioEstreno) > 25;
	}

	// METODO toString
	@Override
	public String toString(){
		return "pelicula [Titulo:" + tituloPelicula + ", Director:" + director + ", Año Estreno:" + anioEstreno + ", Género:" + genero + ", Duración:" + duracionMin + " minutos]";
	}


	public String getTituloPelicula(){
		return tituloPelicula;
	}
	

}