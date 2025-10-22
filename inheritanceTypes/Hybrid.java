package com.inheritanceTypes;


class A{
	void methodA() {
		System.out.println("class A");
	}
}
class B extends A{
	void methodB() {
		System.out.println("class B");
	}
}
class C extends B{
	void methodC() {
		System.out.println("class c");
	}
}
class D extends B{
	void methodD() {
		System.out.println("class D");
	}
}
public class Hybrid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C c=new C();
		c.methodC();
		D d=new D();
        d.methodD();
	}

}
