package assignments;

public class Assignment9 {

	public static void main(String[] args) {
		int a=10;
		int b=20;
			if(a>b && b<a) {
				System.out.println("AND");
				
			}
			if(a<b || b<a) {
				System.out.println("OR");
			}
			
			
				if(!(a>b && b<a)) {
					System.out.println("AND NOT");
				}
				if(!(a>b || b<a)) {
					System.out.println("AND OR");
				}
			
		
		

	}

}
