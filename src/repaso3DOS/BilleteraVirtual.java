package repaso3DOS;

public class BilleteraVirtual extends MedioDePago {
	private String nombreAPP;

	public BilleteraVirtual(String titular, String nombreAPP) {
		super(titular);
		this.nombreAPP = nombreAPP;
	}

	public String getNombreAPP() {
		return nombreAPP;
	}

	public void setNombreAPP(String nombreAPP) {
		this.nombreAPP = nombreAPP;
	}

	@Override
	public void procesarPago (double monto) {
		System.out.println("Procesando pago por "+ monto + " en la app "+ nombreAPP +" a nombre de "+ super.getTitular());
	}
}
