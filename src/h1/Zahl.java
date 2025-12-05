package h1;

public class Zahl {
	
		boolean even;
		boolean small;
		boolean positive;
		int num;	
	

		public void setEven() {
			if (num % 2 != 0) {
				even=false;
			}
			else {
					even=true;
			}
		}
		
		public void setSmall() {
			if (num >= 100) {
				small=false;
			}
			else {
				small=true;
			}
			
		}
		public void setPositive() {
			if (num<=0) {
				positive=false;
			}
			else {
				positive= true;
			}
		}
	
}
