package model;

import java.sql.Date;

// persona è una classe astratta in quanto non deve essere instanziata,
//(non possiamo ricavare un ogetto)
//ma deve servire solo come modello per le èntità più specifiche
public abstract class Persona {
	//1)Attributi Privati:
	private int id;
	private String nome;
	private String cognome;
	private String cf;
	private String citta;
	private String genere;
	private Date dataNascita;
	private String gruppoSanguigno;
	private String piazza;
	private String civico;
	
	//2)Setter e Getter pubblici(conseguenza degli attributi privati):
	//2,1) Setter: è un metodo che ha come tipo di ritorno void(non ha un return)
	//e ha sempre un argomento omonimo dell'attributo
	
	public void setId(int id) {
		this.id=id;
	}
	//Getter: è un metodo che ha un tipo di ritorno sempre diverso da void.
	//in particolare il tipo di ritorno coincide con quello dell'attributo
	//da cui vogliamo prendere il valore.
	//il Getter di un model non ha mai argomenti
	
	public int getId() {
		return id; 
		// non usiamo il this perchè non avendo nessun conflitto
		//di nomenclature è automaticamente specificato
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getCf() {
		return cf;
	}

	public void setCf(String cf) {
		this.cf = cf;
	}

	public String getCitta() {
		return citta;
	}

	public void setCitta(String citta) {
		this.citta = citta;
	}

	public String getGenere() {
		return genere;
	}

	public void setGenere(String genere) {
		this.genere = genere;
	}

	public Date getDataNascita() {
		return dataNascita;
	}

	public void setDataNascita(Date dataNascita) {
		this.dataNascita = dataNascita;
	}

	public String getGruppoSanguigno() {
		return gruppoSanguigno;
	}

	public void setGruppoSanguigno(String gruppoSanguigno) {
		this.gruppoSanguigno = gruppoSanguigno;
	}

	public String getPiazza() {
		return piazza;
	}

	public void setPiazza(String piazza) {
		this.piazza = piazza;
	}

	public String getCivico() {
		return civico;
	}

	public void setCivico(String civico) {
		this.civico = civico;
	}
	
	//3) Overload del Costruttore
	
	//4) Overraide dei metodi: equals, hashcode, toString

	
}
