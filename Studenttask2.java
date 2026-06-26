package soham;

public class Studenttask2 {
	String name;
	int age;
	
	Studenttask2(String name, int age){
		this.name=name;
		this.age=age;
		
		System.out.println("Name:" + name);
		System.out.println("Age:"+ age);
		System.out.println();
	}
	public static void main(String[] args) {
		Student s1 = new Student("Soham");
		Student s2 = new Student("Aiswarya");
	}
		
		
	}


