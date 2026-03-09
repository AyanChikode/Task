package com.Task.Task.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Authdto {
	
	@NotBlank(message=" Email is Required....")
	private String email;
	@NotNull(message=" Password Is Required...")
	@Size(min = 6, message=" password must be at least 6 characters")
	private String password;

}
