package soham;

public class JavaConstructor {
	JavaConstructor(){
		System.out.println("Hello im constructor");
		}
	    JavaConstructor(String name){
	    	System.out.println("Hello im constructor 2");
	    }
	    JavaConstructor(int a){
	    	System.out.println(a);
	    }
        public static void main(String[] args) {
		JavaConstructor obj1 = new JavaConstructor();
		JavaConstructor obj2 = new JavaConstructor();
		JavaConstructor obj3 = new JavaConstructor();
		}
}
