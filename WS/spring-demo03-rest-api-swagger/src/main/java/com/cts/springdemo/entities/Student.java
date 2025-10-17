package com.cts.springdemo.entities;

import java.util.Objects;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="Students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long studentId;
	
	@NotBlank(message = "Full Name is a mandatetory field")
	private String fullName;
	
	@NotNull(message = "Full Name is a mandatetory field")
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	@Valid
	@NotNull(message = "Contact is a mandatory field")
	@Embedded
	private ContactInfo contact;
		
	@ManyToOne
	private Course course;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(Long studentId, String fullName, Gender gender, ContactInfo contact, Course course) {
		super();
		this.studentId = studentId;
		this.fullName = fullName;
		this.gender = gender;
		this.contact = contact;
		this.course = course;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public ContactInfo getContact() {
		return contact;
	}

	public void setContact(ContactInfo contact) {
		this.contact = contact;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	@Override
	public int hashCode() {
		return Objects.hash(contact, course, fullName, gender, studentId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(contact, other.contact) && Objects.equals(course, other.course)
				&& Objects.equals(fullName, other.fullName) && gender == other.gender
				&& Objects.equals(studentId, other.studentId);
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", fullName=" + fullName + ", gender=" + gender + ", contact="
				+ contact + ", course=" + course + "]";
	}
	
	
}
