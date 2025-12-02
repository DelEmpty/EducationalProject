package testPersone;

public class Avvio {

	public static void main(String[] args) {

		Persona p1 = new Persona();
		Persona p2 = new Persona();
		Persona p3 = new Persona();

		p1.nome="Alessandra";
		p1.cognome="Addio";
		p1.eta=39;

		p2.nome="Nunzio";
		p2.cognome="De Simone";
		p2.eta=18;

		p3.nome="Antonio";
		p3.cognome="Acanfora";
		p3.eta=31;

		Persona[] persone = new Persona[3];
		persone[0]=p1;
		persone[1]=p2;
		persone[2]=p3;

		for (int i = 0; i < persone.length;i++) {
			persone[i].schedaPersona();
		}

		for (Persona p: persone) {
			p.schedaPersona();
		}

	}
}
