package OOPS;

abstract class WILD{
	abstract void sound();
	
	void common_method() {
		System.out.println("common method");
	}
}

class Lion extends WILD{
	@Override
	void sound() {
		// TODO Auto-generated method stub
		System.out.println("abstarct method");
		
	}
}

public class abstractt  {
	
	public static void main(String[] args) {
		Lion L=new Lion();
		L.sound();
		L.common_method();
		
		
	}

	

}
