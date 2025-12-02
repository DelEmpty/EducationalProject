package algoritmiNotevoli;

import java.util.ArrayList;
import java.util.Scanner;

public class GestoreIO {
	
	String stringReader(String suggerimento){
		System.out.print(suggerimento);
		Scanner input = new Scanner(System.in);
		return input.nextLine();
	}

	int intReader(String suggerimento){
		System.out.print(suggerimento);
		Scanner input = new Scanner(System.in);
		return Integer.parseInt(input.nextLine());
	}

	double doubleReader(String suggerimento){
		System.out.print(suggerimento);

		Scanner input = new Scanner(System.in);
		return Double.parseDouble(input.nextLine());
	}

	void menu() {
		System.out.println("*************************MENU****************");
		System.out.println("1) Conta");
		System.out.println("2) Conta considerando solo i numeri pari");
		System.out.println("3) Conta considerando solo i numeri dispari");
		System.out.println("4) Conta stampando solo i multipli di 10");
		System.out.println("5) Esci");
		System.out.println("*********************************************");
	}

	void countPrint(ArrayList<Integer> numeri) {
		for(int i = 0 ; i < numeri.size(); i++) {
			System.out.println(numeri.get(i));
		}
	}
	
	void pause() {
		stringReader("\nPress Enter to Continue...");
	}
	
	void errorPrint(int scelta,String errore) {
		System.err.println(scelta + " " + errore);
	}
}
