package com.example.mycoursesdomain.model

import com.google.gson.annotations.SerializedName

data class CoursesInTermResponse(

	@field:SerializedName("CoursesInTermResponse")
	val coursesInTermResponse: List<CoursesInTermResponseItem?>? = null
)

data class CoursesInTermResponseItem(

	@field:SerializedName("prerequisiteId")
	val prerequisiteId: Int? = null,

	@field:SerializedName("courseCode")
	val courseCode: String? = null,

	@field:SerializedName("departmentId")
	val departmentId: Int? = null,

	@field:SerializedName("description")
	val description: String? = null,

	@field:SerializedName("type")
	val type: String? = null,

	@field:SerializedName("groupNumber")
	val groupNumber: Int? = null,

	@field:SerializedName("studentId")
	val studentId: Int? = null,

	@field:SerializedName("studyYear")
	val studyYear: Int? = null,

	@field:SerializedName("doctorName")
	val doctorName: String? = null,

	@field:SerializedName("isOpen")
	val isOpen: Boolean? = null,

	@field:SerializedName("credits")
	val credits: Int? = null,

	@field:SerializedName("doctorId")
	val doctorId: Int? = null,

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("registrationDate")
	val registrationDate: String? = null,

	@field:SerializedName("links")
	val links: String? = null,

	@field:SerializedName("semester")
	val semester: Int? = null,

	@field:SerializedName("lap")
	val lap: Boolean? = null
)
