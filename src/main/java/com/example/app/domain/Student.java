package com.example.app.domain;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Student {

	private Integer id;

	@NotBlank
	@Size(max = 30)
	private String name;

	@NotNull
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthday;

	@NotBlank
	@Size(max = 30)
	private String loginId;

	@NotBlank
	private String loginPass;

	private String status;

	private String title;
private String detail;
private String title1;
private String detail1;
private String title2;
private String detail2;
private String title3;
private String detail3;
private String title4;
private String detail4;
private String title5;
private String detail5;

}
