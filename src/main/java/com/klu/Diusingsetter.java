package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Diusingsetter
{

 public static void main(String[] args) 
 {
  @SuppressWarnings("resource")
  ApplicationContext context=new ClassPathXmlApplicationContext("beanconfig.xml");
     Student student=context.getBean("student",Student.class);
     student.display();
 }

}