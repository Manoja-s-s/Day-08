class Program {

	public static void main(String[] args) {
		var a = 10;
		a++; // a++ -> Post Increment
		System.out.println(a);
		a--; // a-- -> Post Decrement
		System.out.println(a);
		var b = ++a + ++a; // ++a + ++a --> Pre-Increment + Pre-Increment a = 10 --> 11, a = 11 --> 12; a = 12, b = 11 + 12 --> 23
		System.out.println(b);
	
	}

}
