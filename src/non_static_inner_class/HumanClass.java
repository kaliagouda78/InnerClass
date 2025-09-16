package non_static_inner_class;
class People{
	private String name;
	private int age;
	private Heart heart;
	protected People(String name, int age) {
		super();
		this.name = name;
		this.age = age;
		this.heart=new Heart(72);
	}
	public void discribe() {
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Heart bit per minute :"+this.heart.getHeartbit());
	}
	private class Heart{
		private int heartbit;

		protected Heart(int heartbit) {
			super();
			this.heartbit = heartbit;
		}

		public int getHeartbit() {
			return heartbit;
		}

		public void setHeartbit(int heartbit) {
			this.heartbit = heartbit;
		}
		
	}
	
}
public class HumanClass {

	public static void main(String[] args) {
		People p=new People("SUbham", 18);
		p.discribe();
	}

}
