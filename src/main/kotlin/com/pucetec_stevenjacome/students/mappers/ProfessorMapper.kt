package com.pucetec_stevenjacome.students.mappers

import com.pucetec_stevenjacome.students.dto.ProfessorResponse
import com.pucetec_stevenjacome.students.entities.Professor

fun Professor.toResponse() = ProfessorResponse(
    id = this.id,
    name = this.name,
    email = this.email
)