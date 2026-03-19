package com.example.helpiandroid.data.model

import com.google.gson.annotations.SerializedName

data class CategoryResponse(
    @SerializedName("status") val status: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: CategoryData
)

data class CategoryData(
    @SerializedName("currentPage") val currentPage: Int,
    @SerializedName("pageLimit") val pageLimit: Int,
    @SerializedName("totalItems") val totalItems: Int,
    @SerializedName("totalPages") val totalPages: Int,
    @SerializedName("categories") val categories: List<Category>
)

data class Category(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("path") val path: String,
    @SerializedName("updated_at") val updatedAt: String,
    @SerializedName("display_order") val displayOrder: Int,
    @SerializedName("status") val status: Int,
    @SerializedName("supporting_documents") val supportingDocuments: List<String>,
    @SerializedName("services") val services: List<CategoryService>,
    @SerializedName("description") val description: String?,
    @SerializedName("tags") val tags: List<String>,
    @SerializedName("faqs") val faqs: List<String>
)

data class CategoryService(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("is_end_service") val isEndService: Boolean,
    @SerializedName("level") val level: Int
)