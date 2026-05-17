package com.example.prasad.module1Introduction;

import com.example.prasad.module1Introduction.impl.EmailNotificationService;
import com.example.prasad.module1Introduction.impl.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

//	@Autowired
//	final NotificationService notificationService; // Field Dependancy Injection
//
//	public Module1IntroductionApplication(@Qualifier("emailNotif") NotificationService notificationService) {
//		this.notificationService = notificationService; // Constructor Dependancy Injection
//	}

	@Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		for(var notificationService: notificationServiceMap.entrySet()){
			System.out.println(notificationService.getKey());
			notificationService.getValue().send("Hello World!");
		}

	}


}
