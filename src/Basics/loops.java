package Basics;

public class loops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String [] Arrays = {"Malfoy", "Crabbe", "Goyle", "Pansy", "Dean"};
		String [] Softdrinks={"apples", "bananas", "candy", "chocolate", "coffee", "tea"};
 		for (String arry: Arrays) {
			System.out.println(arry);
		}
 		
 		for (String drink:Softdrinks) {
 			if(drink=="coffee") {
 				System.out.println("yes we have drink is " +drink);
 			}
 			
 		}

	}

}
