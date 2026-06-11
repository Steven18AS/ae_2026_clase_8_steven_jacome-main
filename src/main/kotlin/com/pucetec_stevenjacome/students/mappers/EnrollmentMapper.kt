package com.pucetec_stevenjacome.students.mappers

import com.pucetec_stevenjacome.students.dto.EnrollmentResponse
import com.pucetec_stevenjacome.students.entities.Enrollment

fun Enrollment.toResponse() = EnrollmentResponse(
    id = this.id,
    createdAt = this.createdAt.toString(),
    status = this.status,
    subject = this.subject.toResponse(),
    student = this.student.toResponse()
)