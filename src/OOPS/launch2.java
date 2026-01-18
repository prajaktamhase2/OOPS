package OOPS;

class Calc{
	 int num1;// instance variable
	 int num2;
	 int n;
	 
	 void add() {
		 num1=10;
		 num2=20;
		 int res=num1+num2;// res- local variable
		 System.out.println(res);
	 }
	 void sub() {
		 //int n;
		 int res=num1-num2;
		 //System.out.println(res);
		 System.out.println(n);
	 }
}

public class launch2 {
	
	public static void main(String[] args) {
		
		
		 Calc c=new Calc();
		 c.add();
		 
		 
		 for (int i=0;i<4;i++) {
			 System.out.println(i);
		 }
		 //i=20;
	}

}
