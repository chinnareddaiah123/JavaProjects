package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseBody;

import com.student.dao.StudentDAO;
import com.student.dto.StudentInformation;

@Component
public class StudentService {
	@Autowired
	StudentDAO studentDAO;
	public String StudentRegistration(StudentInformation studentInformation)
	{
		 return studentDAO.studentRegistration(studentInformation);
	}
	public boolean StudentLogin(String email,String password)
	{
		if(studentDAO.studentLogin(email, password))
		{
			return true;
		}
		else
			return false;
	}
	public List StudentDetails()
	{
		return studentDAO.studentDetails();
	}
}
