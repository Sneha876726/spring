package com.autowiring.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Emp1 {

    @Autowired
    @Qualifier("address")
	private Address1 address;

	public Emp1() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Emp1(Address1 address) {
		super();
		this.address = address;
	}

	public Address1 getAddress() {
		return address;
	}

	public void setAddress(Address1 address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Emp1 [address=" + address + "]";
	}


	}



