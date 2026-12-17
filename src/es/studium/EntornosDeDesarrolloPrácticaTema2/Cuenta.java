package es.studium.EntornosDeDesarrolloPrácticaTema2;

public class Cuenta
{

	int numeroCuenta;
	double saldo;
	Cliente cliente;
	
	public Cuenta(int numeroCuenta, double saldo, Cliente cliente)
	{
		super();
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.cliente = cliente;
	}

	public int getNumeroCuenta()
	{
		return numeroCuenta;
	}

	public void setNumeroCuenta(int numeroCuenta)
	{
		this.numeroCuenta = numeroCuenta;
	}

	public double getSaldo()
	{
		return saldo;
	}

	public void setSaldo(double saldo)
	{
		this.saldo = saldo;
	}

	public Cliente getCliente()
	{
		return cliente;
	}

	public void setCliente(Cliente cliente)
	{
		this.cliente = cliente;
	}
	
	public void mostrarDatos()
	{
		System.out.println("Número de cuenta: "+ getNumeroCuenta());
		System.out.println("Saldo: " + getSaldo());
		System.out.println("Titular: " + cliente.getNombre());
	}
	
}
