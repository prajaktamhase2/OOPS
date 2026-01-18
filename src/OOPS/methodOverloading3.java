package OOPS;

public class methodOverloading3 {
	public static void main(String[] args) {
		System.out.println("main method with string of args[]");
		main(44);
		main("Rohan",4);
	}
	
	public static void main(int args) {
		System.out.println("main method with int of args");
	}
	
	public static void main(int[] args) {
		System.out.println("main method with int[] of args");
	}
	
	public static void main(String name,int age) {
		System.out.println("main method with int and string of args");
	}
	
	// CAN WE OVERLOAD MAIN METHOD IN JAVA ?
	// YES WE CAN OVERLOAD MAIN METHOD IN JAVA HOWEVER JVM ENVOKE SUCH A MAIN METHOD WHICH IS HAVING ARGUMENTS AS A STRING OF ARGS AS A PARAMETER.
	  
	
	}


