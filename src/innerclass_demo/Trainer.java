package innerclass_demo;

public class Trainer {

	class Student{
		int mark=490;
		public int getMark() {
		return this.mark;	
		}
	}
	public static void main(String[] args) {
		Trainer c=new Trainer();
		
		Trainer.Student student=c.new Student();
		System.out.println(student.mark);
	}

}
