package gestionePersoneArray;

public interface IgestoreIO {
	String leggiStringa(String suggerimento);
	int leggiIntero(String suggerimento);
	double leggiDecimale(String suggerimento);
	void formPersona(Persona p);
	void schedaPersona(Persona p);
}


