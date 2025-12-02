package controller;
import model.*;
import view.*;


public class Avvio {

	public static void main(String[] args) {
		GestoreIO view = new GestoreIO();
		Persona p = new Dipendente();
		Persona m = new  Manager();
		
		view.form(m);
	}

}
