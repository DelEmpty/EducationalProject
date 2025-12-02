
public class Avvio {

	public static void main(String[] args) {
		int scelta = 0;
		
		double num1 =0;
		double num2 =0;


		//Primo Accoppiamento: Avvio-GestoreIO;
		GestoreIO view = new GestoreIO();

		//Secondo Accoppiamento: Avvio-Calcolatrice;
		Calcolatrice calc = new Calcolatrice();

		do {
			view.menu();
			scelta=view.leggInt("Scegli un Operazione: ");
			
			if(scelta>=1 && scelta<=5) {
				num1 =view.leggDouble("Inserisci il primo numero");
				num2 =view.leggDouble("Inserisci il secondo numero");
			}
			switch(scelta) {

			case 1:
				calc.somma(num1,num2);
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 2:
				calc.sottrazzione(num1, num2);
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 3:
				calc.prodotto(num1, num2);
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 4:
				calc.divisione(num1, num2);
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 5:
				calc.resto(num1, num2);
				view.leggiStringa("Premi un tasto per continuare....");
				break;

			case 6:
				view.leggiStringa("Programma Chiuso");
				break;

			default:
				System.err.println("Opzione non Contemplata");
				view.leggiStringa("Premi un tasto per continuare....");
			}
		}while(scelta!=6);

	}
}
