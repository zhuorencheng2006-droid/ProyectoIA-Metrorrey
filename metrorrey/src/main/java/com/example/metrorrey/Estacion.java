package com.example.metrorrey;
import java.util.*;


public class Estacion {
	
	private String nombre;
	private double x; //coordenada x en el plano para función heurística
	private double y; //coordenada y en el plano para función heurística
	private boolean subterranea;
	private Set<String> lineas;
	
	public Estacion(String nombre, double x, double y,boolean subterranea, Set<String> lineas) {
		this.nombre=nombre;
		this.x=x;
		this.y=y;
		this.subterranea=subterranea;
		this.lineas=lineas;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public double getX() {
		return x;
	}
	
	public double getY() {
		return y;
	}
	
	public Set<String> lineas(){
		return lineas; 
	}

	public boolean isSubterranea() {
		return subterranea;
	}

}
