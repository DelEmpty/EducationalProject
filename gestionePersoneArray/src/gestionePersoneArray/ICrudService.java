package gestionePersoneArray;

public interface ICrudService {
	/* l'interfaccia è l'elenco delle azioni di una classe specifica
	 * essendo solo un elenco ci interessa dichiarare ma non implementare i metodi.
	 * non implementare i metodi significa non doverci preoccupare degli algoritmi
	 * ma solo delle azioni pensate in modo astratto.*/

	boolean inserisci(Persona p);

	Persona leggi(String cf);
	Persona[] leggi();

	boolean modifica(Persona p);
	boolean elimina(String cf);

}
