package com.inheritanceTypes;
class GrandParent{
	public void method1() {
		System.out.println("this is GrandParent class properties");
	}
	
}
class Parent1 extends GrandParent{
	public void method2() {
		System.out.println("this is parent1 properties");
	}
}
class Child1 extends Parent1{
	public void method3() {
		System.out.println("this is child1 properties");
	}
}
public class MultiLevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child1 c=new Child1();
		c.method1();
		c.method2();
		c.method3();
		
		

	}

}
