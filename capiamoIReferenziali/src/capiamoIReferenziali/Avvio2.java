package capiamoIReferenziali;

public class Avvio2 {

	public static void main(String[] args) {
		//crea tre gatti Pinuzzo,Ciruzzo,Pippuzzo
		//Anni 5,10,15
		//razza: Persiano, Siamese, Europeo
		// obiettivo stampare per ogni gatto la sua scheda
		//ogni gatto deve essere gestito da una specifica variabile
		
		Gatto pinuzzo = new Gatto();
		Gatto ciruzzo = new Gatto();
		Gatto pippuzzo = new Gatto();
		
		pinuzzo.nome ="Pinuzzo";
		pinuzzo.eta = 5;
		pinuzzo.razza = "Persiano";
		
		ciruzzo.nome ="Ciruzzo";
		ciruzzo.eta = 10;
		ciruzzo.razza = "Siamese";
		
		pippuzzo.nome ="Pippuzzo";
		pippuzzo.eta = 15;
		pippuzzo.razza = "Europeo";
		
		
		pinuzzo.schedaGatto();
		ciruzzo.schedaGatto();
		pippuzzo.schedaGatto();
	}

}
