package es.studium.EntornosDeDesarrolloPrácticaTema2;

public class TestBanco
{		
	/*Refactorizamos con variables fijas*/
		private static final double SALDO_INICIAL = 100;
		private static final double IMPORTE_TRANSFERENCIA = 50;
		private static final double PREMIO_RIFA = 100;
		private static final double PAGO_HACIENDA = 30;

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		/* Antonio y Beatriz se hacen clientes del banco */
		Cliente antonio = new Cliente(/*DNI:*/"123456789Z", /*Nombre:*/"Antonio Alonso", /*Dirección:*/"Av.Pueblo Saharaui, s/n");
		Cliente beatriz = new Cliente(/*DNI:*/"987654321A", /*Nombre:*/"Beatriz Benítez", /*Dirección:*/"Calle Sol, 4");
		
		/* Por defecto, todas las cuentas nuevas tienen 100€ */
		Cuenta cuentaAntonio = new Cuenta(/*Número de cuenta:*/48151, /*Saldo:*/SALDO_INICIAL, /*Titular:*/antonio);
		Cuenta cuentaBeatriz = new Cuenta(/*Número de cuenta:*/62342, /*Saldo:*/SALDO_INICIAL, /*Titular:*/beatriz);
		
		/* Antonio y Beatriz consultan el saldo */
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
		
		/* Beatriz transfiere 50€ a Antonio */
		transferir(cuentaBeatriz, cuentaAntonio);
		
		/* Antonio y Beatriz vuelven a consultar su saldo para comprobar que todo ha ido bien */
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
		
		/* Antonio gana 100€ en una rifa y lo ingresa en su cuenta */
		cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + PREMIO_RIFA);
		
		/* Beatriz tiene que pagar 30€ a hacienda y retira el dinero */
		cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - PAGO_HACIENDA);
		
		/* Antonio y Beatriz consultan de nuevo el saldo de su cuenta. */
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
		
		/*Antonio transfiere 50€ a Beatriz y vuelven a consultar el saldo de su cuenta*/
		transferir(cuentaAntonio, cuentaBeatriz);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
	}

	//Métodos extraídos
	
	private static void transferir(Cuenta origen, Cuenta destino)
	{
		origen.setSaldo(origen.getSaldo() - IMPORTE_TRANSFERENCIA);
		destino.setSaldo(destino.getSaldo() + IMPORTE_TRANSFERENCIA);
	}

	private static void mostrarSaldos(Cuenta cuenta1, Cuenta cuenta2)
	{
		/*Extraemos variables locales*/
		String nombreTitular1 = cuenta1.getCliente().getNombre();
		String nombreTitular2 = cuenta2.getCliente().getNombre();
		
		System.out.println("La cuenta de " + nombreTitular1 + " tiene "+ cuenta1.getSaldo() + " euros.");
		System.out.println("La cuenta de " + nombreTitular2 + " tiene "+ cuenta2.getSaldo() + " euros.");
	}
}