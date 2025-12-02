package algoritmiNotevoli;
import java.util.ArrayList;


public class Logica {
	GestoreIO view = new GestoreIO();

	ArrayList<Integer> count(int num1, int num2) {
		ArrayList<Integer> numeri = new ArrayList<>();

		view.stringReader("\nConta da " + num1 + " a " + num2 +":\n");

		if(num1<num2) {
			for(int i = num1; i <= num2; i++) {
				numeri.add(i);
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

	ArrayList<Integer> equalCount(int num1, int num2) {
		ArrayList<Integer> numeri = new ArrayList<>();

		view.stringReader("\nConta da " + num1 + " a " + num2 +":\n");

		if(num1<num2) {
			for(int i = num1; i <= num2; i++) {
				if(i%2 == 0) {
					numeri.add(i);
				}
			}

		}else if(num1>num2){
			for(int i = num1; i >= num2; i--) {
				if(i%2 == 0) {
					numeri.add(i);
				}
			}

		}else if (num1 == num2) {
			System.err.println("non posso contare se i due numeri sono uguali");
		}
		return numeri;
	}
	
	
	ArrayList<Integer> oddCount(int num1, int num2) {
		ArrayList<Integer> numeri = new ArrayList<>();

		view.stringReader("\nConta da " + num1 + " a " + num2 +":\n");

		if(num1<num2) {
			for(int i = num1; i <= num2; i++) {
				if(i%2 != 0) {
					numeri.add(i);
				}
			}
		}else if(num1>num2){
			for(int i = num1; i >= num2; i--) {
				if(i%2 == 1) {
					numeri.add(i);
				}
			}
		}else if (num1 == num2) {
			System.err.println("non posso contare se i due numeri sono uguali");
		}
		return numeri;
	}
	
	
	ArrayList<Integer> x10Count(int num1, int num2) {
		ArrayList<Integer> numeri = new ArrayList<>();

		view.stringReader("\nConta da " + num1 + " a " + num2 +":\n");

		if(num1<num2) {
			for(int i = num1; i <= num2; i++) {
				if(i%10 == 0) {
					numeri.add(i);
				}
			}
		}else if(num1>num2){
			for(int i = num1; i >= num2; i--) {
				if(i%10 == 0) {
					numeri.add(i);
				}
			}
		}else if (num1 == num2) {
			System.err.println("non posso contare se i due numeri sono uguali");
		}
		return numeri;
	}
}
