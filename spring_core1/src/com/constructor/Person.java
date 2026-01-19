package com.constructor;

public class Person {
private String Name;
private int personId;

public Person(String Name,int personId) {
	this.Name=Name;
	this.personId=personId;
}

@Override
public String toString() {
	return this.Name+"  :"  +this.personId;
}


}
