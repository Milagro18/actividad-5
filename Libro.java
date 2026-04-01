package Actividad_5;

import java.security.PublicKey;

public class Libro {

	String Titulo;
	String Autor;
	String ISBN;
	int Ejemplares;
	
	public Libro () {		
		
	}

	
	
	public Libro(Libro c) {
		this.Titulo = c.Titulo;
		this.Autor = c.Autor;
		this.ISBN = c.ISBN;
		this.Ejemplares = c.Ejemplares;
	}



	public Libro (String titulo, String autor, String iSBN, int ejemplares) {
		Titulo = titulo.toUpperCase();
		Autor = autor;
		ISBN = iSBN;
		Ejemplares = ejemplares;
		
	}

	public String getTitulo() {
		return Titulo;
		
	}

	public void setTitulo(String titulo) {
		Titulo = titulo.toUpperCase();
		
	}

	public String getAutor() {
		return Autor;
		
	}

	public void setAutor(String autor) {
		Autor = autor;
		
	}

	public String getISBN() {
		return ISBN;
		
	}

	public void setISBN(String iSBN) {
		ISBN = iSBN;
		
	}

	public int getEjemplares() {
		return Ejemplares;
		
	}

	public void setEjemplares(int ejemplares) {
		Ejemplares = ejemplares;
		
	}

	public String Datos() {
		
		return "Libro [Titulo=" + Titulo + ", Autor=" + Autor + ", ISBN=" + ISBN + ", Ejemplares=" + Ejemplares + "]";
		
	}
	  
	
	public boolean Prestamo() {
		System.out.println("USted ha realizado un prestamo de un libro.");
		Ejemplares -= 1;


		 if (Ejemplares > 0) {
         return true;
         
	}
		 else {
			 
			 return false;
			 
		 }
				
				
			}
	public boolean Devolucion() {
		System.out.println("Usted ha hecho una devolucion");
		this.Ejemplares++;
		return true;
	}
		 

	}
	
	

