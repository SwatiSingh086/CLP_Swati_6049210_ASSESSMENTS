package com.example.demo.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDTO {

	 private int id;

	 @NotBlank(message = "Name cannot be empty")
	 @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
	    private String name;

	 @NotBlank(message = "Email cannot be empty")
	 @Email(message = "Invalid email format")
	 private String email;

	 public UserDTO() {}

	 public UserDTO(int id, String name, String email) {
	        this.id = id;
	        this.name = name;
	        this.email = email;
	    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}

