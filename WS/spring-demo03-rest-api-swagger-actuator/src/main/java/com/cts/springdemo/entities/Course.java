package com.cts.springdemo.entities;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="courses")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long courseId;
	
	@NotBlank(message = "Title is an mandatory field")
	@Size(min = 5,max = 25, message = "Title must be of 5 to 25 chars in length only.")
	private String title;
	
	@NotNull(message = "Fee is a mandatory field")
	@Min(value = 0,message = "Fee can not be negative")
	private Double fee;
	
	public Course() {
		
	}

	public Course(Long courseId, String title, Double fee) {
		super();
		this.courseId = courseId;
		this.title = title;
		this.fee = fee;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Double getFee() {
		return fee;
	}

	public void setFee(Double fee) {
		this.fee = fee;
	}

	@Override
	public int hashCode() {
		return Objects.hash(courseId, fee, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return Objects.equals(courseId, other.courseId) && Objects.equals(fee, other.fee)
				&& Objects.equals(title, other.title);
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", title=" + title + ", fee=" + fee + "]";
	}
	
}
