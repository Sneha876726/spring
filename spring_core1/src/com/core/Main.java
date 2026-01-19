package com.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

 public static void main(String[] args) {
  // TODO Auto-generated method stub

  ApplicationContext ctx=new ClassPathXmlApplicationContext("applicationContext.xml");

  MasterCard ms=ctx.getBean("mc",MasterCard.class);
  System.out.println(ms);

  PaymentAppClass ps =ctx.getBean("p",PaymentAppClass.class);
   ps.pay("paya", 894840);


 }

}