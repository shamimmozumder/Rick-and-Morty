
package com.sslwireless.rickandmorty.data.remote

import com.google.gson.annotations.SerializedName

data class CharacterResponse(
    @SerializedName("info")
    val info: PageInfo,

    @SerializedName("results")
    val results: List<CharacterDto>
)

data class PageInfo(
    @SerializedName("count")
    val count: Int,

    @SerializedName("pages")
    val pages: Int,

    @SerializedName("next")
    val next: String?,

    @SerializedName("prev")
    val prev: String?
)

data class CharacterDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("status")
    val status: String,

    @SerializedName("species")
    val species: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("gender")
    val gender: String,

    @SerializedName("origin")
    val origin: CharacterOrigin,

    @SerializedName("location")
    val location: CharacterLocation
)

data class CharacterOrigin(
    @SerializedName("name")
    val name: String,

    @SerializedName("url")
    val url: String
)

data class CharacterLocation(
    @SerializedName("name")
    val name: String,

    @SerializedName("url")
    val url: String
)
