import java.util.Scanner;

public class GestoreIO {
	String leggiStringa(String suggerimento){
		System.out.print(suggerimento);
		// Istanzio l'ogetto scanner per fare gli input dinamici.
		@SuppressWarnings("resource")//questi suppressed warnings sono stati aggiunti dall'ide per togliere i warning dall'imput
		Scanner input = new Scanner(System.in);
		return input.nextLine(); //nextLine è il metodo che fa fare input dinamico
	}

	int leggInt(String suggerimento){
		System.out.print(suggerimento);
		@SuppressWarnings("resource")
		Scanner input = new Scanner(System.in);
		return Integer.parseInt(input.nextLine());
	}

	@SuppressWarnings("resource")
	double leggDouble(String suggerimento){
		System.out.print(suggerimento);
		Scanner input = new Scanner(System.in);
		return Double.parseDouble(input.nextLine());
	}

	void menu() {
		System.out.println("*****MENU*****");
		System.out.println("1) SOMMA");
		System.out.println("2) SOTTRAZZIONE");
		System.out.println("3) PRODOTTO");
		System.out.println("4) DIVISIONE");
		System.out.println("5) RESTO");
		System.out.println("6) ESCI");
		System.out.println("**************");
	}

	void stampaRisultato (double risultato,String nomeOp) {
		System.out.println(nomeOp + ": " + risultato);
	}
	
	void stampaErrore(int scelta,String errore) {
		System.err.println(scelta + " " + errore);

	}
}
