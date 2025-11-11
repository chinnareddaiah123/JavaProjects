package com.student.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
@Entity
public class StudentInformation {
	@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
  private String name;
  private String email;
  private String password;
  private long mobileNumber;
  private String gender;
  private String address;
  
}
