package repaso2DOS;

public class Persona {
	
	private String nombre;
	private int edad;
	public Persona(String nombre, int edad) {
		super();
		this.nombre = nombre;
		this.edad = edad;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public void verificarEdad() {
		if (edad > 0) {
			System.out.println(nombre +" tiene " + edad + " años");
		} else {
			System.out.println(nombre +" no nacio" );
			
		}
				
	}
	
}
