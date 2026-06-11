package com.pucetec_stevenjacome.students.mappers

import com.pucetec_stevenjacome.students.dto.SubjectResponse
import com.pucetec_stevenjacome.students.entities.Subject

fun Subject.toResponse() = SubjectResponse(
    id = this.id,
    name = this.name,
    code = this.code,
    professor = this.professor.toResponse()
)