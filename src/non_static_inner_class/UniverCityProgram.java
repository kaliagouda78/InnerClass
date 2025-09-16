package non_static_inner_class;
class UniverCity{
	private String name;

	protected UniverCity(String name) {
		super();
		this.name = name;
	}

	@Override
	public String toString() {
		return "UniverCity [name=" + name + "]";
	}
	public class Department{
		private String name;
		private String headOfDepartment;
		protected Department(String name, String headOfDepartment) {
			super();
			this.name = name;
			this.headOfDepartment = headOfDepartment;
		}
		@Override
		public String toString() {
			return "Department [name=" + name + ", headOfDepartment=" + headOfDepartment + "]";
		}
		
	}
}
public class UniverCityProgram {

	public static void main(String[] args) {
		UniverCity  university=new UniverCity("BU");
		System.out.println(university);
		UniverCity.Department cse= university.new Department("CSE", "Mr. Ram");
		System.out.println(cse);

	}

}
