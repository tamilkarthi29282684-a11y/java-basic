package language;
interface exam {
	public void midterm();
}
interface subject {
	public void tamil();
}
interface favsubject {
	public void english ();
}
class marks implements midterm,tamil,english{
	public void average() {
	System.out.println("my examination");
	}
	public void tamil();
		
	  

