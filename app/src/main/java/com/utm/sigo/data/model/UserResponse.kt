package com.utm.sigo.data.model

import com.google.gson.annotations.SerializedName

data class UserResponse(
    @SerializedName("active") val active: Boolean? = null,
    @SerializedName("messageControl") val messageControl: String? = null,
    @SerializedName("accessModule") val accessModule: String? = null,
    @SerializedName("passwordId") val passwordId: Long? = null,
    @SerializedName("registed") val registered: String? = null,
    @SerializedName("profileName") val profileName: String? = null,
    @SerializedName("email") val email: String? = null,
    @SerializedName("id") val id: Long? = null,
    @SerializedName("username") val username: String,
    @SerializedName("roles") val roles: List<String>? = null,
    @SerializedName("bearer") val token: String
)
