package repaso3UNO;

public class MaterialDigital {
	private String titulo;

	public MaterialDigital(String titulo) {
		super();
		this.titulo = titulo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public void mostrarDescrippcion() {
		System.out.println("Material disponible en la biblioteca digital");
	}
}
