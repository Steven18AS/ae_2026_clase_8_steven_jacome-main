package com.pucetec_stevenjacome.students.mappers

import com.pucetec_stevenjacome.students.dto.StudentRequest
import com.pucetec_stevenjacome.students.dto.StudentResponse
import com.pucetec_stevenjacome.students.entities.Student

fun StudentRequest.toEntity(): Student {

    return Student(
        name= name,
        email= email,

    )
}

fun Student.toResponse(): StudentResponse {
    return StudentResponse(
        id= id,
        name= name,
        email= email,
    )
}