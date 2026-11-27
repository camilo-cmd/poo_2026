package ejercicioCINCO;

public class Rectangulo {
	private int base;
	private int altura;
	
	public Rectangulo(int base, int altura) {
		super();
		this.base = base;
		this.altura = altura;
	}

	public int getBase() {
		return base;
	}

	public void setBase(int base) {
		this.base = base;
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		this.altura = altura;
	}
	
	public void calcularAreaR() {
		System.out.println("Area del rectangulo es: "+ base * altura);
	}
	public void calcularAreaT() {
		System.out.println("Area del Triangulo es: "+ base * altura /2);
	}
	
}
