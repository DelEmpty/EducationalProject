
public class Avvio {

	public static void main(String[] args) {
		int scelta = 0;
		
		double num1 =0;
		double num2 =0;
		double risultato = 0;


		//Primo Accoppiamento: Avvio-GestoreIO;
		GestoreIO view = new GestoreIO();

		//Secondo Accoppiamento: Avvio-Calcolatrice;
		Calcolatrice calc = new Calcolatrice();

		do {
			view.menu();
			scelta=view.leggInt("Scegli un Operazione: ");
			
			if(scelta>=1 && scelta<=5) {
				num1 =view.leggDouble("Inserisci il primo numero: ");
				num2 =view.leggDouble("Inserisci il secondo numero: ");
			}
			switch(scelta) {

			case 1:
				risultato = calc.somma(num1,num2);
				view.stampaRisultato(risultato, "Somma");
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 2:
				risultato = calc.sottrazione(num1, num2);
				view.stampaRisultato(risultato, "Sottrazzione");
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 3:
				risultato = calc.prodotto(num1, num2);
				view.stampaRisultato(risultato, "Prodotto");
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 4:
				risultato = calc.divisione(num1, num2);
				view.stampaRisultato(risultato, "Divisione");
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 5:
				risultato = calc.resto(num1, num2);
				view.stampaRisultato(risultato, "Resto");
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 6:
				view.leggiStringa("Programma Chiuso");
				break;

			default:
				view.stampaErrore(scelta,"non è una scelta contemplata");
				view.leggiStringa("Premi un tasto per continuare....");
			}
		}while(scelta!=6);
	}
}
