package view;

import java.sql.Date;
import java.util.Scanner;

import model.Dipendente;
import model.Manager;
import model.Persona;

public class GestoreIO implements IGestoreIO{

	@Override
	public String leggiStringa(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return input.nextLine();
	}

	@Override
	public int leggInt(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Integer.parseInt(input.nextLine());
	}

	@Override	
	public double leggiDecimale(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Double.parseDouble(input.nextLine());
	}

	@Override
	public Date leggiData(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Date.valueOf(input.nextLine());
	}

	@Override
	public void form(Persona p) {
		p.setNome(leggiStringa("Nome: "));
		p.setCognome(leggiStringa("Cognome: "));
		p.setCf(leggiStringa("Codice Fiscale: "));
		p.setCitta(leggiStringa("Città: "));
		p.setGenere(leggiStringa("Genere: "));
//		p.setDataNascita(leggiData("Data di Nascita: "));
		p.setGruppoSanguigno(leggiStringa("gruppo Sanguigno: "));
		p.setPiazza(leggiStringa("Piazza: "));
		p.setCivico(leggiStringa("Civico: "));
		((Dipendente)p).setStipendio(leggiDecimale("Stipendio: "));
		// ((Dipendente)p) è il cast di Dipendente su Persona
		if(p instanceof Manager) {
			((Manager)p).setAreaResp(leggiStringa("Area Responsabile: "));
		}
	}

	@Override
	public void leggInt(Persona p) {
		// TODO Auto-generated method stub

	}

}
