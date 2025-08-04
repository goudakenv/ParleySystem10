package com.example.app.domain;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Material {

	private Integer id;

	@NotBlank
	@Size(max = 30)
	private String name;

	@Size(max = 30)
	private String publisher;

	@Size(max = 100)
	private String note;

	private MaterialType materialType;
	private LocalDateTime created;
	private String status;

	private Integer rentalId;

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
