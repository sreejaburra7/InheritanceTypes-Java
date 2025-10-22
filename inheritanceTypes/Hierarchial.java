package com.inheritanceTypes;

class parent1{
	public void car() {
		System.out.println("car is red color");
	}
}
class child1 extends parent1{
	public void car() {
		System.out.println("car is black color");
	}
}
class child2 extends parent1{
	public void car() {
		System.out.println("car is red color");
	}
}
public class Hierarchial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child1 c1=new child1();
		c1.car();
		child2 c2=new child2();
		c2.car();


	}

}
