package OOPS;

public class PolYmorphism_MethodOverloading {
	public void methodoverloading(int a, int b) {
		System.out.println("a+b value is =  "+(a+b));
		
	}
	public void methodoverloading(int a, int b,int c) {
		System.out.println("a+b+C value is =  "+(a+b+c));
		
	}
	public void methodoverloading(int a, int b,int c,int d) {
		System.out.println("a+b+C+d value is =  "+(a+b+c+d));
		
	}
	public static void main(String[] args) {
		PolYmorphism_MethodOverloading MOL=new PolYmorphism_MethodOverloading();
		MOL.methodoverloading(3, 5);
		MOL.methodoverloading(3, 5,9);
		MOL.methodoverloading(1, 20, 20, 50);
		
		
	}
	

}
