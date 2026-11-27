package ejercicioCUATRO;

public class main {

	public static void main(String[] args) {
		CuentaBancaria saldo = new CuentaBancaria(0);
		
		saldo.setSaldo(100000);
		
		System.out.println("mi cuenta tine: "+ saldo.getSaldo() +" pesos");

	}

}
