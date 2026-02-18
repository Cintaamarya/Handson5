package com.example.spring_di_lab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringDiLabApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDiLabApplication.class, args);


	}

	//GET
	@GetMapping("/ambil-data")
	public String mengembalikanData() {
		return "Sebuah data";
	}
}

//POST

//PUT

//DELETE
