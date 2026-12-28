
package com.example.askasenior.data.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("_id")
    val id: String? = null,
    val collegeId: String? = null,
    val fullName: String? = null,
    val email: String? = null,
    val academicYear: Int? = null,
    val role: String? = null,
    val profilePicture: String? = null
)
