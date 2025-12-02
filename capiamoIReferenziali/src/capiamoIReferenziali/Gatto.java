package capiamoIReferenziali;

public class Gatto {
	String nome;
	String razza;
	int eta;

	void miagola() {
		/*Il this è una keyword che rappresenta un generico indirizzo
		 *  di memoria il this assumera il valore dell'indirizzo di memoria
		 *  dell'ogetto che sta richiamando il metodo*/
		System.out.println("Miao da parte di " + this.nome);
		System.out.println(this);
	}

	void schedaGatto(){
		System.out.println("Nome: " + this.nome);
		System.out.println("Età: " + this.eta);
		System.out.println("Razza: " + this.razza);


	}
}
