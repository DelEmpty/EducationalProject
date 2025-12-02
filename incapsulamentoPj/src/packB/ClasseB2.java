package packB;

import packA.ClasseA;

public class ClasseB2 extends ClasseA{ //claseB2 è figlia di ClasseA
	void testIncapsulamento() {
		ClasseA a = new ClasseA();
		System.out.println(a.pubblico);// Puo accedere
		System.out.println(this.protetto);//  Puo accedere ma solo con .this perchè ha ereditato gli attributi di ClasseA
		System.out.println(a.diDefault);//  NON Puo accedere
		System.out.println(a.privato);//  NON Puo accedere
	}
}
