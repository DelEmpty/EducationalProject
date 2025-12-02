package packB;

import packA.ClasseA;

public class ClasseB1 {
	void testIncapsulamento() {
		ClasseA a = new ClasseA();
		System.out.println(a.pubblico);// Puo accedere
		System.out.println(a.protetto);//  NON Puo accedere
		System.out.println(a.diDefault);//  NON Puo accedere
		System.out.println(a.privato);//  NON Puo accedere
	}
}
