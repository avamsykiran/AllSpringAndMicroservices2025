package com.cts.springdemo.entities;

import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class ContactInfo {
	String mobileNumber;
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
