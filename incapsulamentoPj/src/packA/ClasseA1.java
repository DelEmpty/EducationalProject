package packA;

public class ClasseA1 {
	
	void testIncapsulamento() {
		ClasseA a = new ClasseA();
		System.out.println(a.pubblico);// Puo accedere
		System.out.println(a.protetto);//  Puo accedere
		System.out.println(a.diDefault);//  Puo accedere
		System.out.println(a.privato);//  NON Puo accedere ,Come Gandalf
		
	}
}
