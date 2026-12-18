package es.studium.EntornosDeDesarrolloPrácticaTema2;

/**
 * Representa a un cliente del banco con sus datos identificativos 
 * y de contacto.
 *
 * @author Julio
 * @version final
 */

public class Cliente
{
	/** DNI del cliente. */
	String dni;
	
	/** Nombre del cliente. */
	String nombre;
	
	/** Dirección del cliente. */
	String direccion;
	
	/**
	 * Crea un nuevo cliente con su DNI, nombre y dirección.
	 *
	 * @param dni 		DNI del cliente.
	 * @param nombre    Nombre del cliente.
	 * @param direccion Dirección del cliente.
	 */
	public Cliente(String dni, String nombre, String direccion)
	{
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.direccion = direccion;
	}

	/**
	 * Devuelve el DNI del cliente.
	 *
	 * @return DNI del cliente.
	 */
	public String getDni()
	{
		return dni;
	}
	
	/**
	 * Actualiza el DNI del cliente.
	 *
	 * @param dni Nuevo DNI del cliente.
	 */
	public void setDni(String dni)
	{
		this.dni = dni;
	}

	/**
	 * Devuelve el nombre del cliente.
	 *
	 * @return Nombre del cliente.
	 */
	public String getNombre()
	{
		return nombre;
	}

	/**
	 * Actualiza el nombre del cliente.
	 *
	 * @param nombre Nuevo nombre del cliente.
	 */
	public void setNombre(String nombre)
	{
		this.nombre = nombre;
	}
	
	/**
	 * Devuelve la dirección del cliente.
	 *
	 * @return Dirección del cliente.
	 */
	public String getDireccion()
	{
		return direccion;
	}

	/**
	 * Actualiza la dirección del cliente.
	 *
	 * @param direccion Nueva dirección del cliente.
	 */
	public void setDireccion(String direccion)
	{
		this.direccion = direccion;
	}
	
	/**
	 * Muestra por consola el DNI, el nombre y la dirección del cliente.
	 */
	public void mostrarDatos()
	{
		System.out.println("DNI: "+ getDni());
		System.out.println("Nombre: " + getNombre());
		System.out.println("Dirección: " + getDireccion());
	}

}