package repaso3UNO;

public class LibroDigital extends MaterialDigital{

	public LibroDigital(String titulo) {
		super(titulo);
	}
	
	
	@Override
	public void mostrarDescrippcion() {
		System.out.println( super.getTitulo() +" Se puede leer en pantalla");
	}
}
