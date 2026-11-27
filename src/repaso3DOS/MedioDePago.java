package repaso3DOS;

public class MedioDePago {
	private String titular;

	public MedioDePago(String titular) {
		super();
		this.titular = titular;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}
	
	public void procesarPago (double monto) {
		System.out.println("Procesando pago por "+ monto);
	}
}
