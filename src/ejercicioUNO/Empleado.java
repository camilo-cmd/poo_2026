package ejercicioUNO;

//este es del ejercicio 1 pero del trabajo de herencia

public class Empleado extends Persona  {
	
	private int sueldo;

	public Empleado(String nombre, int edad, int sueldo) {
		super(nombre, edad);
		this.sueldo = sueldo;
	}

	public int getSueldo() {
		return sueldo;
	}

	public void setSueldo(int sueldo) {
		this.sueldo = sueldo;
	}
	
	
	
	
	
}
