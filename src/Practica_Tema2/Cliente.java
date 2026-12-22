package Practica_Tema2;

public class Cliente {

	String DNI;
	String Nombre;
	String Direccion;
	
	public Cliente(String dNI, String nombre, String direccion) {
		super();
		DNI = dNI;
		Nombre = nombre;
		Direccion = direccion;
	}

	public String getDNI() {
		return DNI;
	}

	public void setDNI(String dNI) {
		DNI = dNI;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}
	
	public void mostrarDatos() {

		System.out.println("Dirección: "+Direccion);
		System.out.println("Nombre: "+Nombre);
		System.out.println("Dirección: "+Direccion);

		}
	
	
}
