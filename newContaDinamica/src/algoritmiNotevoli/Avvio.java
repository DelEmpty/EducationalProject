package algoritmiNotevoli;

public class Avvio {

	public static void main(String[] args) {

		Logica conta = new Logica();
		GestoreIO view = new GestoreIO();

		int scelta = 0;
		
		int num1 = 0;
		int num2 = 0;

		do {
			view.menu();
			
			scelta = view.intReader("\nSeleziona opzione: ");

			if(scelta >= 1 && scelta <= 4) {
				num1 = view.intReader("Inserisci il primo numero: ");
				num2 = view.intReader("Inserisci il secondo numero: ");
			}

			switch(scelta) {
			case 1:
				view.countPrint(conta.count(num1, num2));
				view.pause();
				break;
				
			case 2:
				view.countPrint(conta.equalCount(num1, num2));
				view.pause();
				break;
				
			case 3:
				view.countPrint(conta.oddCount(num1, num2));
				view.pause();
				break;
				
			case 4:
				view.countPrint(conta.x10Count(num1, num2));
				view.pause();
				break;
				
			case 5:
				view.stringReader("Programma Chiuso");
				break;
				
			default:
				view.errorPrint(scelta, " Non è un opzione contemplata");
				view.pause();
			}
		}while(scelta != 5);


	}
}
