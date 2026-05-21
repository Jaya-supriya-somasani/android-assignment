package com.example.sampleproject.datamanager

import com.google.gson.annotations.SerializedName

data class ContentModel(
    @SerializedName("q")
    val queData: String,
    @SerializedName("a")
    val aData: String,
    @SerializedName("h")
    val hData: String
)