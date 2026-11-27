package repaso2DOS;

public class Preceptor extends Persona {
	
	private String curso;

	public Preceptor(String nombre, int edad, String curso) {
		super(nombre, edad);
		this.curso = curso;
	}

	public void mostrarDatos() {
		System.out.println(super.getNombre()+" tiene " + super.getEdad() + " años y tiene el curso " + curso);
	}
}
