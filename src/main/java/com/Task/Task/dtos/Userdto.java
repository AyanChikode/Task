package com.Task.Task.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Userdto {

	@NotBlank(message="Name Is Required....")
	private String name;
	@NotBlank(message="Email Is Required....")
	private String email;
	@NotNull(message="Moblie Number Is Required...")
	private String moblieNo;
	@NotBlank(message="Password Is Required...")
	private String password;
	
	
}