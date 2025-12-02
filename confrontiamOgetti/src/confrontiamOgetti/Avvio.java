package confrontiamOgetti;

public class Avvio {

	public static void main(String[] args) {

		Persona p1 = new Persona();
		System.out.println("Persona 1: " + p1);
		Persona p2 = new Persona();
		System.out.println("Persona 2: " + p2);
		
		p1.nome = "Ugo";
		p2.nome = "Ugo";
		/*Il == non si usa mai per confrontare 2 oggetti in quanto
		 * la verifica viene fatta su i riferimenti e non sugli attributi*/
		System.out.println(p1 == p2);
		/*Per il Pool di stringhe, stringhe uguali vengono ricondotte allo stesso riferimento;
		 * quindi se usiamo il == ci viene dato true perche confronto un indirizzo con se stesso.
		 * Nell'Esempio di sotto Avremo true perchè confrontiamo due volte lo stesso indirizzo
		 * e non i valori effettivi(Non confronto veramente Ugo con Ugo)*/
		System.out.println(p1.nome == p2.nome);

		String nome1 = "Pippo";
		String nome2 = "Pippo";
		
		/*Le Variabili nome1 e nome2 memorizzano lo stesso indirizzo di memoria
		 * in quanto Stringhe Uguali sono riconducibili allo stesso riferimento(Coordinate);
		 * TUTTAVIA se usiamo la combo new + Costruttore forziamo la creazione di un nuovo riferimento
		 * anche se ha lo stesso valore di un altra Stringa.
		 * Quindi Se creo due Stringhe con new + Costruttore e assegno loro due valori uguali("Pippo","Pippo")
		 * il == darebbe false.
		 * Per risolvere Il Problema dobbiamo usare .equals() che confronta gli oggetti basandosi solo con gli attributi*/
		String nome3 = new String("Pippo");
		
		System.out.println(nome1 == nome2);
		
		System.out.println(nome1 == nome3);
		/*Usando il metodo .equals riusciamo a confrontare realmente rispetto agli attributi di due Oggetti
		 * Nell'esempio di sotto avrò true perchè confronto
		 *  Pippo con Pippo e non gli Indirizzi di Memoria(Coordinate)*/
		System.out.println(nome1.equals(nome3));
		
		String name1 = "Ubaldo";
		String name2 = "UbAldO";
		
		System.out.println(name1.equals(name2));
		System.out.println(name1.equalsIgnoreCase(name2)); //Ignora il Case Sensitive
	}

}

//don't