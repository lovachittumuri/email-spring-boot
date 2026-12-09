package com.email.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.email.bean.Email;

@RestController
public class EmailController {

	@Autowired(required = true)
	private JavaMailSender mailSend;

	@GetMapping("/")
	public String sayHello() {
		return "Hello This is Lova Chittumuri";
	}
	
	
	@PostMapping("/mail")
	public Email sendEmail(@RequestBody Email email) {
		SimpleMailMessage sms=new SimpleMailMessage();
		sms.setTo(email.getTo());
		sms.setSubject(email.getSubject());
		sms.setText(email.getText());
		mailSend.send(sms);
		return email;
	}

}
