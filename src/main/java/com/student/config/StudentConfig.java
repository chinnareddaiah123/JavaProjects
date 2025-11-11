package com.student.config;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages = "com.student")
public class StudentConfig {
	@Bean
	public InternalResourceViewResolver internalResourceViewResolver()
	{
		return new InternalResourceViewResolver("/", ".jsp");

	}
	@Bean
	 public Scanner scannerClassBean()
	 {
		 return new Scanner(System.in);
	 }
	@Bean
	public EntityManagerFactory entityManagerFactoryBean()
	{
		return Persistence.createEntityManagerFactory("StudentManageMent_System_using_SpringWeb_MVC");
	}
	
}
