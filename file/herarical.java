package file;

class food {
	public void biriyani() {
		System.out.println("i like");
	}
}
class chickenrice extends food{
	public void biriyani();
	System.out.println("spicy");
}
class eggrice extends food{
	public void biriyani();
System.out.println("little bit");
}
public class herarical{
	public static void main(String[]args) {
		food a = new food();
		food c = new chickenrice();
		food e = new eggrice();
		
	}  
}
