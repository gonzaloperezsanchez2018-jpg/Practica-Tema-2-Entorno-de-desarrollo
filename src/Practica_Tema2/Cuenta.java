package Practica_Tema2;

//Datos que necesita una cuenta registrada

public class Cuenta {
	
	int idCuenta;
	double Saldo;
	Cliente cliente;
	
	//Generar constructores

	public Cuenta(int idCuenta, double saldo, Cliente cliente) {
		super();
		this.idCuenta = idCuenta;
		Saldo = saldo;
		this.cliente = cliente;
	}
	
	//Generar getters y setters

	public int getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(int idCuenta) {
		this.idCuenta = idCuenta;
	}

	public double getSaldo() {
		return Saldo;
	}

	public void setSaldo(double saldo) {
		Saldo = saldo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public void mostrarDatos() {

		System.out.println("Id: "+ idCuenta);
		System.out.println("Saldo: "+Saldo);
		System.out.println("Nombre cliente "+ cliente);

		}
	
}
