package es.studium.EntornosDeDesarrolloPrácticaTema2;

public class Cliente
{

	String dni;
	String nombre;
	String direccion;
	
	public Cliente(String dni, String nombre, String direccion)
	{
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.direccion = direccion;
	}

	public String getDni()
	{
		return dni;
	}

	public void setDni(String dni)
	{
		this.dni = dni;
	}

	public String getNombre()
	{
		return nombre;
	}

	public void setNombre(String nombre)
	{
		this.nombre = nombre;
	}

	public String getDireccion()
	{
		return direccion;
	}

	public void setDireccion(String direccion)
	{
		this.direccion = direccion;
	}
	
	
	public void mostrarDatos()
	{
		System.out.println("DNI: "+ getDni());
		System.out.println("Nombre: " + getNombre());
		System.out.println("Dirección: " + getDireccion());
	}
	
	
}
