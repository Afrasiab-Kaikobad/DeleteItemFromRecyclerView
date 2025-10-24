package com.example.deleteitemfromrecyclerview

import java.io.Serializable

data class Student(
    val id: Int,
    val name: String,
    val age: Int,
    val gender: String,
    var isSelected: Boolean = false
): Serializable