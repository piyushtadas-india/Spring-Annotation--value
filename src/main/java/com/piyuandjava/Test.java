package com.piyuandjava;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {

public static void main(String[] args) {
	
	ApplicationContext context = new AnnotationConfigApplicationContext(Confi.class);
             Student stds = context.getBean(Student.class);
	         stds.getStudent();
}}
