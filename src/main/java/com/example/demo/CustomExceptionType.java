package com.example.demo;

public class CustomExceptionType {

	private String exceptionCode;
	private String exceptionMessage;
	private String exceptionDate;
	public String getExceptionCode() {
		return exceptionCode;
	}
	public void setExceptionCode(String exceptionCode) {
		this.exceptionCode = exceptionCode;
	}
	public String getExceptionMessage() {
		return exceptionMessage;
	}
	public void setExceptionMessage(String exceptionMessage) {
		this.exceptionMessage = exceptionMessage;
	}
	public String getExceptionDate() {
		return exceptionDate;
	}
	public void setExceptionDate(String exceptionDate) {
		this.exceptionDate = exceptionDate;
	}
	public CustomExceptionType(String exceptionCode, String exceptionMessage, String exceptionDate) {
		super();
		this.exceptionCode = exceptionCode;
		this.exceptionMessage = exceptionMessage;
		this.exceptionDate = exceptionDate;
	}
	public CustomExceptionType() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "CustomExceptionType [exceptionCode=" + exceptionCode + ", exceptionMessage=" + exceptionMessage
				+ ", exceptionDate=" + exceptionDate + "]";
	}
	
	
}
