package algoritmiNotevoli;
import java.util.ArrayList;


public class Logica {
	GestoreIO view = new GestoreIO();

	ArrayList<Integer> count(int num1, int num2) {
		ArrayList<Integer> numeri = new ArrayList<>();

		view.stringReader("\nConta da " + num1 + " a " + num2 +":\n");

		if(num1<num2) {
			for(int i = num1; i <= num2; i++) {
				
			}

		}else if(num1>num2){
			for(int i = num1; i >= num2; i--) {
				numeri.add(i);
			}

		}else if (num1 == num2) {
			System.err.println("non posso contare se i due numeri sono uguali");
		}
		return numeri;
	}
	
	

	void count(int i, ArrayList<Integer> numeri){
		numeri.add(i);
	}

	void equal(int i, ArrayList<Integer> numeri){
		if(i%2 == 0) {
			numeri.add(i);
		}
	}
	
	void odd(int i, ArrayList<Integer> numeri){
		if(i%2 != 0) {
			numeri.add(i);
		}
	}
	
	void xTen(int i, ArrayList<Integer> numeri){
		if(i%10 == 0) {
			numeri.add(i);
		}
	}
}
