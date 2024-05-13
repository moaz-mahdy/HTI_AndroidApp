package com.example.domain.models

import com.google.gson.annotations.SerializedName

data class StudentResponse(

	@field:SerializedName("studentId")
	val studentId: Int? = null,

	@field:SerializedName("phoneNumber")
	val phoneNumber: String? = null,

	@field:SerializedName("dateOfEnrollment")
	val dateOfEnrollment: String? = null,

	@field:SerializedName("credits")
	val credits: Int? = null,

	@field:SerializedName("departmentId")
	val departmentId: Int? = null,

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("gpa")
	val gpa: Float? = null,

	@field:SerializedName("dateOfBirth")
	val dateOfBirth: String? = null,

	@field:SerializedName("department")
	val department: String? = null,

	@field:SerializedName("email")
	val email: String? = null,

	@field:SerializedName("expenses")
	val expenses: Int? = null
)
