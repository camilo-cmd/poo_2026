package ejercicioUNO;

public class main {
	
	public static void main(String[] args) {
		Persona per1 = new Persona("papu",18);
		Persona per2 = new Persona("jaun",100);
		
		System.out.println("la persona es: "+ per1.getNombre() +" y su edad es de: "+ per1.getEdad() +" años");
		System.out.println("la persona es: "+ per2.getNombre() +" y su edad es de: "+ per2.getEdad() +" años");
		
		//-----------------herencia-----------------------------
		
		Empleado trabajador = new Empleado("merentiel",30,30);
		
		System.out.println("el empleado: "+ trabajador.getNombre() +" tiene: " + trabajador.getEdad()+ " años y su sueldo es de: "+ trabajador.getSueldo() +" pesos" );
	}
}
