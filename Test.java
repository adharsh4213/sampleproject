package coom;

import java.util.ArrayList;

public class Test {
      public static void main(String args[])
      {
    	  Driver d1=new Driver(1,"adharsh","auto",254564);
    	  Driver d2=new Driver(2,"bhanu","lorry",784877);
    	  Driver d3=new Driver(3,"sai","lorry",88277);
    	  Driver d4=new Driver(4,"vamshi","car",47754);
    	  Driver d5=new Driver(5,"naveen","car",84788);
    	  Driver d6=new Driver(6,"dhoni","auto",949490);
    	  Driver d7= new Driver(7,"uday","car",44551);
    	  ArrayList<Driver> driver=new ArrayList<Driver>();
    	  driver.add(d1);
    	  driver.add(d2);
    	  driver.add(d3);
    	  driver.add(d4);
    	  driver.add(d5);
    	  driver.add(d6);
    	  driver.add(d7);
       Travel t=new Travel();
     boolean re=  t.isCarDriver(d4);
        System.out.println(re);
       String s= t.retriveByDriverId(driver,5);
       System.out.println(s);
       int i=t.retriveCountDriver(driver,"car");
    	  System.out.println(i);
    	  t.retriveDriver(driver, "car");
      }
	
	
	
}
