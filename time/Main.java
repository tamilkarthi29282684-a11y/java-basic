package time;

public class Main {
	public static void main(String[]args) {
		long StartTime,EndTime;
		StringBuffer StringBuffer = new StringBuffer("hello");
		StartTime = System.nanoTime();
		for(int i=0;i<10000;i++) {
			StringBuffer.append("world");
		}
		EndTime = System.nanoTime();
		System.out.println("StringBuffer Time:"+(EndTime-StartTime)+"ns");
		StringBuilder StringBulider = new StringBuilder("hello");
		StartTime = System.nanoTime();
		for(int i=0;i<10000;i++) {
			StringBuilder.append("w orld");
		}
		EndTime = System.nanoTime();
		System.out.println("StringBuilder Time:"+(EndTime-StartTime)+"ns");
	}

}
