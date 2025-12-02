package gestionePersoneArray;

public class Avvio {

	public static void main(String[] args) {
		GestoreIO view = new GestoreIO();		
		Persona p = new Persona();
		System.out.println(p);
		
		view.formPersona(p);
		view.schedaPersona(p);
		
		
	}

}
