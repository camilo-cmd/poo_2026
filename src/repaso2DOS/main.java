package repaso2DOS;

public class main {

	public static void main(String[] args) {
		
		Docente prof = new Docente ("alan", 29, "redes");
		Preceptor precep = new Preceptor ("pablito",-50,"5to 3ra");
		
		prof.verificarEdad();
		prof.mostrarDatos();
		precep.verificarEdad();
		precep.mostrarDatos();
	}

}