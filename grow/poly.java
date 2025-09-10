package grow;
interface a {
	public void name();
}
interface b {
	public void age();
}
interface c {
	public void college();
}
class d implements a,b,c{
	public void name() {
		System.out.println("this is tamil");
	}
	public void age() {
		System.out.println(19);
	}
	public void college() {
		System.out.println("agni");
	}
}
public class poly {
	public static void main(String[]args) {
		d obj = new d();
		obj.name();
		obj.age();
		obj.college();
	}
}

