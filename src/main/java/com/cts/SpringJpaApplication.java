package com.cts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.cts.dao.UsersDAO;
import com.cts.enitity.Doctor;
import com.cts.enitity.Pateint;

@SpringBootApplication
public class SpringJpaApplication {

	public static void main(String[] args) {
		ApplicationContext ctx= SpringApplication.run(SpringJpaApplication.class, args);
		UsersDAO uDao = ctx.getBean(UsersDAO.class);
//		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter emailId: ");
//		String emailId= sc.nextLine();
//		System.out.println("Enter username: ");
//		String username = sc.nextLine();
//		System.out.println("Enter password: ");
//		String password = sc.nextLine();
//		
//		Users u = new Users();
//		u.setEmailId(emailId); u.setPassword(password); u.setUserName(username);
//		
//		uDao.addUser(u);
//		
//		List<Users> list = uDao.getAllUsers();
//		for(Users user : list) {
//			System.out.println(user);
//		}
		
		Doctor doctor = new Doctor();
    	doctor.setEmailId("dd@aa.com");
    	doctor.setMedicalArea("Heart");
    	doctor.setPassword("123");
    	doctor.setUserName("Asim");
    	uDao.addUser(doctor);
    	
    	Pateint pa = new Pateint();
    	pa.setBp(45);
    	pa.setEmailId("abc@aa.com");
    	pa.setPassword("123");
    	pa.setDisease("hiehjei");
    	pa.setUserName("Raj");
    	uDao.addUser(pa);
	    System.exit(0);
		
		
	}

}
