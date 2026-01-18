package OOPS;

class Student {
	String name;
	int age;
	 int id;
	 
	 void studying() {
		 System.out.println("Student is studying");
	 }
	 
	 void playing() {
		 System.out.println("Student is playing");
	 }
}

public class launch1 {

	public static void main(String[] args) {
		
		Student st= new Student(); //object creating syntax
		
		st.studying();
		st.playing();
		

	}

}
