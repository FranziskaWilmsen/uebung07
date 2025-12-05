package h1;

public class H1_main {

	public static void main (String []args) {
		
	Zahl objekt = new Zahl();
	
		objekt.num = -55;
		
		objekt.setEven();
		objekt.setPositive();
		objekt.setSmall();
		
		System.out.println(objekt.even);
		System.out.println(objekt.positive);
		System.out.println(objekt.small);
		
	}	
}		