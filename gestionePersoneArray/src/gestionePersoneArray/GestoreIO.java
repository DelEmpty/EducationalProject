package gestionePersoneArray;

import java.util.Scanner;

public class GestoreIO implements IgestoreIO{

	@SuppressWarnings("resource")
	@Override
	public String leggiStringa(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return input.nextLine();
	}

	@SuppressWarnings("resource")
	@Override
	public int leggiIntero(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Integer.parseInt(input.nextLine());
	}

	@SuppressWarnings("resource")
	@Override
	public double leggiDecimale(String suggerimento) {
		System.out.println(suggerimento);
		Scanner input = new Scanner(System.in);
		return Double.parseDouble(input.nextLine());
	}

	@Override
	public void formPersona(Persona p) {
		System.out.println(p);
		p.nome=leggiStringa("Inserisci un Nome: ");
		p.cognome=leggiStringa("Inserisci un Cognome: ");
		p.eta=leggiIntero("Inserisci l'Età: ");
		p.citta=leggiStringa("Inserisci una Città: ");
		p.genere=leggiStringa("Inserisci un Genere: ");
		p.cf=leggiStringa("Inserisci un Codice Fiscale: ");
		p.stipendio=leggiDecimale("Inserisci uno Stipendio: ");
	}

	@Override
	public void schedaPersona(Persona P) {
		System.out.println("***********SCHEDA PERSONA***********");
		System.out.println("Nome: " + P.nome);
		System.out.println("Cognome: " + P.cognome);
		System.out.println("Età: " + P.eta);
		System.out.println("Città: " + P.citta);
		System.out.println("Genere: " + P.genere);
		System.out.println("Codice Fiscale: " + P.cf);
		System.out.println("Stipendio: " + P.stipendio);
		System.out.println("************************************");
	}

	public void menu() {
		System.out.println("*****MENU******");
		System.out.println("1) Inserisci persona");
		System.out.println("2) Visualizza persona");
		System.out.println("3) Visualizza scheda persona");
		System.out.println("4) Modifica Scheda persona");
		System.out.println("5) Elimina persona");
		System.out.println("1) Esci dal Programma");
		System.out.println("************************");



	}


	public void verificaOp(boolean risultatoOp, String op) {
		if(risultatoOp) {
			System.out.println("Operazione avvenuta con Successo!");
		}else {
			System.out.println("Operazione fallita!");
		}
	}

}
