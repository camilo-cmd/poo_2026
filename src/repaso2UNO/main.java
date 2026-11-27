package repaso2UNO;

public class main {

	public static void main(String[] args) {
	
		Jugador player1 = new Jugador("papu123");
		Jugador player2 = new Jugador("papu456");
		
		player1.mostrarDatos();
		
		player1.subirNivel();
		player1.subirPuntos(11);
		
		player1.mostrarDatos();
		
		player2.mostrarDatos();
		
		player2.subirNivel();
		player2.subirPuntos(-1);
		
		player2.mostrarDatos();
		

	}

}
