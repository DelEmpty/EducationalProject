package view;

import java.sql.Date;

import model.Persona;

public interface IGestoreIO {
	public String leggiStringa(String suggerimento);
	public int leggInt(String suggerimento);
	public double leggiDecimale(String suggerimento);
	public Date leggiData(String suggerimento);
	public void form(Persona p);
	public void leggInt(Persona p);
	
}
