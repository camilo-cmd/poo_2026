package repaso2DOS;

public class Docente extends Persona{
	
	private String materia;

	public Docente(String nombre, int edad, String materia) {
		super(nombre, edad);
		this.materia = materia;
	}
	
	public void mostrarDatos() {
		System.out.println(super.getNombre()+" tiene " + super.getEdad() + " años y da " + materia);
	}
}
