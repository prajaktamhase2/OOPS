package OOPS;

class Book{
	private int pageNum;
	//setter
	void setPageNum(int pgNo){
		if(pgNo>=0){
			pageNum=pgNo;
		}
		else {
			System.out.println("Kindly add non zero number");
		}
	}
	  
	//getter
	
	void disp() {
		System.out.println("Java and Inheritence is present in pageNumner : " + pageNum);
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		  Book book=new Book();
		  //book.pageNum=4;
		  book.setPageNum(44);
		  // System.out.println(book.pageNum);
		  book.disp();
	}

}
