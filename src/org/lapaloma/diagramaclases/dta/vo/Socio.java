package org.lapaloma.diagramaclases.dta.vo;

public class Socio {
	
	private int numeroSocio;
    private int numeroTelefono;
    private String nombre;
    private CuentaUsuario cuenta;
    
	public int getNumeroSocio() {
		return numeroSocio;
	}
	public void setNumeroSocio(int numeroSocio) {
		this.numeroSocio = numeroSocio;
	}
	public int getNumeroTelefono() {
		return numeroTelefono;
	}
	public void setNumeroTelefono(int numeroTelefono) {
		this.numeroTelefono = numeroTelefono;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public CuentaUsuario getCuenta() {
		return cuenta;
	}
	public void setCuenta(CuentaUsuario cuenta) {
		this.cuenta = cuenta;
	}
    
    

}
