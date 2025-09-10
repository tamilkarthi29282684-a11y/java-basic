package calculator;

interface calculator{
	int operator(int a,int b);
}
class lamba{
	public static void main(String[]args) {
		calculator add = (a,b)->a+b;
		System.out.println("sum:"+add.operator(5,3));
	}
}
