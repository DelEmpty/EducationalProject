package capiamoIReferenziali;

public class Avvio {

	public static void main(String[] args) {
		Gatto g = new Gatto();
		System.out.println(g);
		
		g = new Gatto();
		System.out.println(g);
		
		new Gatto().miagola();
		
		System.out.println(new Gatto());
		System.out.println(new Gatto());
		System.out.println(new Gatto());
		System.out.println(new Gatto());
		System.out.println(new Gatto());
		
		
		int[] numeri = new int[5];
		System.out.println(numeri);
		
		Gatto[] gatti = new Gatto[44];
		
		System.out.println(gatti);
	}

}
