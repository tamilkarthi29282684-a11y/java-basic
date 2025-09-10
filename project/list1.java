package project;
import java.util.ArrayList;
public class list1 {
	public static void main(String args[]) {
		ArrayList<String>languages = new ArrayList<>();
		languages.add("java");
		languages.add("python");
		languages.add("swift");
		System.out.println("Arraylist:" +languages);
		String str = languages.get(2);
		System.out.println("element of index1:"+str);
		languages.set(2,"javascript");
		System.out.println("element of the index 1:"+str);
	     languages.remove(2);
		System.out.println("updated ArrayList :"+languages);
		System.out.println("remove element:"+str);
		
	}

}