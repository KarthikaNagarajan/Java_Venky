package OOPS;

public class Encapsulation_Child {

	
		// TODO Auto-generated method stub
		
		private String name;
		private int marks;
		/**
		 * @return the name
		 */
		public String getName() {
			return name;
		}
		/**
		 * @param name the name to set
		 */
		public void setName(String name) {
			this.name = name;
		}
		/**
		 * @return the marks
		 */
		public int getMarks() {
			
			return marks;
			
		}
		/**
		 * @param marks the marks to set
		 */
		public void setMarks(int marks) {
			if(marks>=0 && marks<=100) {
				this.marks = marks;
			}
		}
		
		

	

}
