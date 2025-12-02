package confrontiamOgetti;

public class Avvio2 {

	public static void main(String[] args) {

		Persona p1 = new Persona();
		Persona p2 = new Persona();

		p1.nome = "Ugo";
		p1.cognome = "Rossi";
		p1.cf = "SAILEI00E03F839U";
		p1.eta = 30;

		p2.nome = "Ugo";
		p2.cognome = "Rossi";
		p2.cf ="arvesrrbarebdrb";
		p2.eta=31;
		
		
		System.out.println(p1.equals(p2));

	}

}
