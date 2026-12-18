package es.studium.EntornosDeDesarrolloPrácticaTema2;

/**
 * Representa una cuenta bancaria asociada a un cliente, 
 * con su número de cuenta, saldo actual y titular.
 *
 * @author Julio
 * @version final
 */

public class Cuenta
{
	/** Número identificador de la cuenta bancaria. */
	int numeroCuenta;
	
	/** Saldo actual disponible en la cuenta. */
	double saldo;
	
	/** Cliente titular de la cuenta bancaria. */
	Cliente cliente;
	
	/**
	 * Crea una nueva cuenta bancaria con su número, saldo inicial y titular.
	 *
	 * @param numeroCuenta Número identificador de la cuenta.
	 * @param saldo        Saldo inicial de la cuenta.
	 * @param cliente      Cliente titular de la cuenta.
	 */
	public Cuenta(int numeroCuenta, double saldo, Cliente cliente)
	{
		super();
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.cliente = cliente;
	}
	
	/**
	 * Devuelve el número de cuenta.
	 *
	 * @return Número identificador de la cuenta.
	 */
	public int getNumeroCuenta()
	{
		return numeroCuenta;
	}

	/**
	 * Actualiza el número de cuenta.
	 *
	 * @param numeroCuenta Nuevo número identificador de la cuenta.
	 */
	public void setNumeroCuenta(int numeroCuenta)
	{
		this.numeroCuenta = numeroCuenta;
	}

	/**
	 * Devuelve el saldo actual de la cuenta.
	 *
	 * @return Saldo actual de la cuenta.
	 */
	public double getSaldo()
	{
		return saldo;
	}

	/**
	 * Actualiza el saldo de la cuenta.
	 *
	 * @param saldo Nuevo saldo de la cuenta.
	 */
	public void setSaldo(double saldo)
	{
		this.saldo = saldo;
	}

	/**
	 * Devuelve el cliente titular de la cuenta.
	 *
	 * @return Cliente titular de la cuenta.
	 */
	public Cliente getCliente()
	{
		return cliente;
	}

	/**
	 * Actualiza el cliente titular de la cuenta.
	 *
	 * @param cliente Nuevo cliente titular de la cuenta.
	 */
	public void setCliente(Cliente cliente)
	{
		this.cliente = cliente;
	}
	
	/**
	 * Muestra por consola el número de cuenta, el saldo 
	 * y el nombre del titular.
	 */
	public void mostrarDatos()
	{
		System.out.println("Número de cuenta: "+ getNumeroCuenta());
		System.out.println("Saldo: " + getSaldo());
		System.out.println("Titular: " + cliente.getNombre());
	}
	
}