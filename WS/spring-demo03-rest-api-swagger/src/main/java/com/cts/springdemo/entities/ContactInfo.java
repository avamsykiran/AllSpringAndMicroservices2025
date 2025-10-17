package com.cts.springdemo.entities;

import java.util.Objects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Embeddable
public class ContactInfo {
	
	@NotBlank(message = "Mobile Number is a mandatetory field")
	@Pattern(regexp = "[1-9][0-9]{9}",message = "Mobile Number is expected to be a 10 digits number.")
	String mobileNumber;
	
	@NotBlank(message = "Mail Id is a mandatetory field")
	@Email(message="Va.lid email id expected")
	String mailId;
	
	public ContactInfo() {
		
	}
	
	public ContactInfo(String mobileNumber, String mailId) {
		super();
		this.mobileNumber = mobileNumber;
		this.mailId = mailId;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(mailId, mobileNumber);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ContactInfo other = (ContactInfo) obj;
		return Objects.equals(mailId, other.mailId) && Objects.equals(mobileNumber, other.mobileNumber);
	}

	@Override
	public String toString() {
		return "ContactInfo [mobileNumber=" + mobileNumber + ", mailId=" + mailId + "]";
	}
	
	
}
