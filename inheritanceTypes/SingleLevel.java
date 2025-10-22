package com.inheritanceTypes;

class Parent{
	public void show() {
		System.out.println("this is parent class");
	}
}
class Child extends Parent{
	public void show() {
		System.out.println("this is child class");
	}
}

public class SingleLevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c=new Child();
		c.show();

	}

}
