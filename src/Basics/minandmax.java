package Basics;

public class minandmax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {1,2,3,4,8,7};
		int min=9;
		int max=0;
		for(int num:arr) {
			if(num<min) {
				min=num;
			}
			else if(num>max){
				max=num;
				
			}
		}
		System.out.println(min +"  "+ max);
	
		

	}

}
