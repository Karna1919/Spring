package com;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Component;
@Component("customer")
@ComponentScan(basePackages = "org")
/*It is the class level annotation 
 *It is used to show the path of Component classes
 *It is an argument annotation which can take basePackage as an argument
 **/
public class CustomerDetails { 
	
	
	private int id;
	private String name;
	private String emailid;
	private long mobilenumber;
	
	public CustomerDetails() {
		System.out.println("Bean is created");
	}
	
	public void displayDetails() {

		System.out.println("Name : "+ name);
	}
}