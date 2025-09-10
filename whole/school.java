package whole;
class education {
		protected String principle = "aravind";
		public void classroom() {
			System.out.println("welcom our school");
		}
		class headmaster extends education{
			public String name = "hod";
			
		}
		class teacher extends headmaster{
			public String name1 = "class";
		}
		public class school{
			public static void main(String[]args) {
				teacher myStudent = new teacher();
				myStudent.classroom();
				System.out.println(myStudent.principle + " " +myStudent.name1);
				
			}
		}

}
