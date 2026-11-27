package repaso3DOS;

public class main {

	public static void main(String[] args) {
		MedioDePago mdp = new MedioDePago("papu");
		Tarjeta tar = new Tarjeta("juan",1234);
		BilleteraVirtual bv= new BilleteraVirtual("pepe","mercadopepe");
		
		mdp.procesarPago(100);
		tar.procesarPago(200);
		bv.procesarPago(300);
	}

}
