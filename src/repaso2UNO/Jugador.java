package repaso2UNO;

public class Jugador {
	private String nombre;
	private int nivel;
	private int puntos;
	
	public Jugador(String nombre) {
		super();
		this.nombre = nombre;
		this.nivel = 1;
		this.puntos = 0;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getPuntos() {
		return puntos;
	}
	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}
	public int getNivel() {
		return nivel;
	}
	public void setNivel(int nivel) {
		this.nivel = nivel;
	}
	
	public void subirNivel() {
		this.nivel++;
	}

	public void subirPuntos(int masP) {
		if (masP > 0) {
            this.puntos += masP;
            System.out.println(nombre + " ganó " + masP + " puntos.");
        } else {
            System.out.println("nao nao, no se pueden sumar puntos negativos o cero");
        }
	}
	
	public void mostrarDatos() {
		System.out.println("el jugador "+ nombre +" es nivel " + nivel + " y sus puntos son " + puntos);
	}
	
}
