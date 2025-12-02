package capiamoIReferenziali;

public class Avvio3 {

	public static void main(String[] args) {
		
		Gatto pinuzzo = new Gatto();

		
		pinuzzo.nome ="Pinuzzo";
		pinuzzo.eta = 5;
		pinuzzo.razza = "Persiano";
		
		System.out.println(pinuzzo);
		pinuzzo.schedaGatto();
		pinuzzo.miagola();
	}

}
