package com.sparklink.employeeservice.exception;


import java.io.Serial;

public class EmployeeInfoByIDNotFoundException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 1L;

	public EmployeeInfoByIDNotFoundException(int employeeId) {

		super(String.format("Employee with Id %d not found", employeeId)); // Displayed message on Console for reference
	}
}
