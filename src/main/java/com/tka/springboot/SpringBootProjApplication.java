package com.tka.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.mypack.Employee;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SpringBootProjApplication implements CommandLineRunner{

	@Autowired
	@Qualifier("student1")
	Student st;
	
	@Autowired
	Person p1;
	
	@Autowired
	Employee e1;
	public static void main(String[] args) {
		SpringApplication.run(SpringBootProjApplication.class, args);
		System.out.println("welcome to spring boot");
	}

	@Override
	public void run(String... args) throws Exception {
	this.st.show();
	this.p1.display();
	this.e1.showmsg();
	}

}
