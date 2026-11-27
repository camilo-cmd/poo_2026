package repaso3UNO;

public class AudioLibro extends MaterialDigital {

	public AudioLibro(String titulo) {
		super(titulo);
	}
	@Override
	public void mostrarDescrippcion() {
		System.out.println( super.getTitulo() +" Se puede escuchar");
	}
}
