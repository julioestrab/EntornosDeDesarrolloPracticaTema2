package es.studium.EntornosDeDesarrolloPrácticaTema2;

/**
 * Clase principal que simula el alta de clientes 
 * y cuentas en el banco, la consulta de saldos, 
 * las transferencias entre cuentas
 * y los movimientos de ingreso y retirada.
 *
 * @author Julio
 * @version Final
 */

public class TestBanco
{		
	/* Refactorizamos con variables fijas. */
		
		/** Saldo inicial por defecto al crear una cuenta bancaria. */
		private static final double SALDO_INICIAL = 100;
		
		/** Importe fijo utilizado en las transferencias entre cuentas. */	
		private static final double IMPORTE_TRANSFERENCIA = 50;
		
		/** Importe ingresado en la cuenta por el premio de la rifa. */
		private static final double PREMIO_RIFA = 100;
		
		/** Importe retirado de la cuenta para el pago a Hacienda. */
		private static final double PAGO_HACIENDA = 30;
	
		
	/**
	 * Método principal que ejecuta la secuencia de operaciones bancarias 
	 * entre Antonio y Beatriz.
	 *
	 * @param args Argumentos de línea de comandos.
	 */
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

  /*Métodos extraídos */
	
	/**
	 * Transfiere un importe fijo (IMPORTE_TRANSFERENCIA) desde una cuenta
	 * de origen hacia una cuenta de destino.
	 *
	 * @param origen  Cuenta desde la que se retira el dinero.
	 * @param destino Cuenta en la que se ingresa el dinero.
	 */
	private static void transferir(Cuenta origen, Cuenta destino)
	{
		origen.setSaldo(origen.getSaldo() - IMPORTE_TRANSFERENCIA);
		destino.setSaldo(destino.getSaldo() + IMPORTE_TRANSFERENCIA);
	}

	/**
	 * Muestra por consola el saldo actual de dos cuentas 
	 * indicando el nombre de cada titular.
	 *
	 * @param cuenta1 Primera cuenta bancaria a consultar.
	 * @param cuenta2 Segunda cuenta bancaria a consultar.
	 */
	private static void mostrarSaldos(Cuenta cuenta1, Cuenta cuenta2)
	{
		/* Extraemos variables locales */
		String nombreTitular1 = cuenta1.getCliente().getNombre();
		String nombreTitular2 = cuenta2.getCliente().getNombre();
		
		System.out.println("La cuenta de " + nombreTitular1 + " tiene "+ cuenta1.getSaldo() + " euros.");
		System.out.println("La cuenta de " + nombreTitular2 + " tiene "+ cuenta2.getSaldo() + " euros.");
	}
}