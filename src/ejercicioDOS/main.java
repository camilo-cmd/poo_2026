package ejercicioDOS;

public class main {
	public static void main(String[] args) {
		
		Libro lb1 = new Libro("las aventuras del... ","salapapa", 1600 );
		Libro lb2 = new Libro("lupin ","holaaa", 1601 );
		
		System.out.println("el bliro: "+ lb1.getTitulo() +" tiene de autor a: "+ lb1.getAutor() +" y salio el año:"+ lb1.getAño());
		System.out.println("el bliro: "+ lb2.getTitulo() +" tiene de autor a: "+ lb2.getAutor() +" y salio el año:"+ lb2.getAño());
	}
}
