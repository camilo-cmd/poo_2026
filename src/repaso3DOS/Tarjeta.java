package repaso3DOS;

public class Tarjeta extends MedioDePago {
	private int ultimosCuatroDigitos;

	public Tarjeta(String titular, int ultimosCuatroDigitos) {
		super(titular);
		this.ultimosCuatroDigitos = ultimosCuatroDigitos;
	}

	public int getUltimosCuatroDigitos() {
		return ultimosCuatroDigitos;
	}

	public void setUltimosCuatroDigitos(int ultimosCuatroDigitos) {
		this.ultimosCuatroDigitos = ultimosCuatroDigitos;
	}
	@Override
	public void procesarPago (double monto) {
		System.out.println("Procesando pago por "+ monto + " de la tarjeta "+ ultimosCuatroDigitos +" a nombre de "+ super.getTitular());
	}
}
