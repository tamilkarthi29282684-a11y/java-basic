package work;
import java.util.linkedList;
import java.util.Queue;

public class queue {
	public static void main(String[]args) {
		queue<String>queue=new linkedList<>();
		queue.offer("Task1");
		queue.offer("Task2");
		queue.offer("Task3");
		queue.add("Task4");
		queue.push("Task5");
		queue.peek();
		System.out.println("queue:"+queue);
		System.out.println("processing:"+queue.poll());
	}

}
