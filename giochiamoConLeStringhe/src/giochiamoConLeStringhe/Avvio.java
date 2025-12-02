package giochiamoConLeStringhe;

public class Avvio {

	public static void main(String[] args) {
		String nome= "Pippo";
		
		//1) toLowerCase: riduce in minuscolo tutti i caratteri
		String risultato = nome.toLowerCase();
		System.out.println(risultato);
		
		//2) toUpperCase: rende in maiuscolo tutti i caratteri
		risultato = nome.toUpperCase();
		System.out.println(risultato);
		
		//3) equals: confronta rispetto ai valori ma dando peso al Case sensitive
		System.out.println(nome.equals("Pippo"));
		
		//4) equalsIgnoreCase: confronta rispetto ai valori ignorando il case Sensitive
		System.out.println(nome.equalsIgnoreCase("pippo"));
		
		//5) length(): è la dimensione della stringa (o del Vettore)
		int dim = nome.length();
		System.out.println(dim);
		
		//6) contains():
		String descrizione = "Pasta Barilla con farina di Grillo";
		System.out.println(descrizione.contains("farina di Grillo"));
		
		//7) contains() + toLowerCase()
		descrizione = "Pasta Barilla con farina di Grillo".toLowerCase();
		System.out.println(descrizione.contains("farina di Grillo".toLowerCase()));
		
		//8) isEmpty(): verifica se la variabile è vuota
		System.out.println(nome.isEmpty());
		String testEmpty = "";
		System.out.println(testEmpty.isEmpty());
		
		//9) isBlank(): verifica se la stringa è di soli Spazi
		String testBlank = "";
		/*anche se è totalmente vuota(senza Spazio) isBlank lo conosce come vioto */
		System.out.println(testBlank.isBlank());
		
		//10)split(): spezza una stringa rispetto ad una ricorrenza
		nome= "Pino,Mauro";
		String[] campi= nome.split(",");
		System.out.println(campi[0] + " " +campi[1]);
		
		//trim(): elimina gli spazi agli estremi di una Stringa
		nome =" Pino ";
		System.out.println("****"+nome+"****");
		System.out.println("****"+nome.trim()+"****");
		
		//replace(): sostituisce il carattere di una stringa con un altro
		nome = "Alessandra";
		risultato = nome.replace('o', 'a');//sostituiamo la o con la a;
		System.out.println(risultato);
		risultato = nome.replace('a', 'o');//sostituiamo la a con la o;
		System.out.println(risultato);
		
		//13) replaceAll(): sostituisce una parte di una stringa con un'altra
		nome = "Alessandro";
		risultato = nome.replaceAll("Ale", "Anto");
		System.out.println(risultato);
		
		//14) charAt(): estrae un solo carattere dalla Stringa,
		//trattando la Stringa stessa come un vettore di char
		char lettera = risultato.charAt(5);
		System.out.println(lettera);
	}
}
