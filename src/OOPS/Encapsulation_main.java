package OOPS;

public class Encapsulation_main {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub(
		Encapsulation_Child EN=new Encapsulation_Child();
		EN.setMarks(95);
		EN.setName("CharaN");
		
		System.out.println(EN.getName()+"------>"+EN.getMarks());
		EN.setMarks(98);
		EN.setName("Mounika");
		System.out.println(EN.getName()+"------>"+EN.getMarks());
		
		

	}

}
