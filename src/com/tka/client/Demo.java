package com.tka.client;

public class Demo {
	private int var=10;
	int var2=10;
	protected int var3=10;
	public int var4=10;
	private Demo() {
		System.out.println("Demo constructor called");
		
	}
	private void m1() {
		System.out.println(111);
	}
	public static Demo m10() {
		Demo obj =new Demo();
		return obj;
		
	}

}
