package Actividad_5;

public class mains {

	public static void main(String[] args) {
		Libro libro1 = new Libro("El principito", "Gabriel", "ISB1", 1 );
		Libro libro2 = new Libro("Rapunzel", "Gabriel", "ISB6", 2 );
		Libro libro3 = new Libro("La bella y la bestia", "Gabriel", "ISB9", 3 );
		Libro libro4 = new Libro("La bella Durmiente", "Gabriel", "ISB4", 4 );
		Libro libro5 = new Libro("Toys Story", "Gabriel", "ISB2", 5 );

		libro1.Prestamo();
		
		libro1.Devolucion();
		
        libro1.setTitulo("Riverdale");		
		
		System.out.println(libro1.Datos());
		System.out.println(libro2.Datos());
		System.out.println(libro3.Datos());
		System.out.println(libro4.Datos());
		System.out.println(libro5.Datos());
		
	}

}
