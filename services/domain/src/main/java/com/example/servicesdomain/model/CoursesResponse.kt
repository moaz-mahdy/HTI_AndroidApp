package com.example.servicesdomain.model

import com.google.gson.annotations.SerializedName

data class CoursesResponse(

	@field:SerializedName("CoursesResponse")
	val coursesResponse: List<CoursesResponseItem?>? = null
)

data class CoursesResponseItem(

	@field:SerializedName("studyYear")
	val studyYear: Int? = null,

	@field:SerializedName("prerequisiteId")
	val prerequisiteId: Any? = null,

	@field:SerializedName("credits")
	val credits: Int? = null,

	@field:SerializedName("courseCode")
	val courseCode: String? = null,

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("description")
	val description: String? = null,

	@field:SerializedName("links")
	val links: String? = null,

	@field:SerializedName("semester")
	val semester: Int? = null,

	@field:SerializedName("lap")
	val lap: Boolean? = null,

	@field:SerializedName("type")
	val type: String? = null,

	@field:SerializedName("department")
	val department: String? = null,

	@field:SerializedName("courseId")
	val courseId: Int? = null
)
