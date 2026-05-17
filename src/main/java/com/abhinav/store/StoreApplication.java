package com.abhinav.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.abhinav.store.controller.OrderService;
import com.abhinav.store.service.StudentService;
import com.abhinav.store.dto.StudentDTO;

@SpringBootApplication
public class StoreApplication {
	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(StoreApplication.class,args);

		var orderService = applicationContext.getBean(OrderService.class);
		orderService.placeOrder();

		StudentService studentService = applicationContext.getBean(StudentService.class);
		StudentDTO student1 = new StudentDTO("John", 85.0f, "ECE");
		studentService.addStudent(student1);
		studentService.getAllStudents();
	}

}
