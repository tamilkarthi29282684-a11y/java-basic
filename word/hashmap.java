package word;
import java.util.TreeMap;

public class hashmap {
	public static void main(String[]args) {
		TreeMap<String,Integer>fruits = new TreeMap<>();
		fruits.put("Apple",3);
		fruits.put("Banana", 5);
		fruits.put("orange",2);
		System.out.println("Banana count:"+fruits.get("Banana"));
		
	}

}
