package javaCrashCourse;

public class ReturnTypes {
	
	int collected_money=2000;
	
	public long get() {
		System.out.println("Collected Amt is: "+ collected_money);
		return collected_money;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ReturnTypes t = new ReturnTypes();
		long received =t.get();
		
		System.out.println(received);

	}

}
