package com.pucetec_stevenjacome.students.controllers

import com.pucetec_stevenjacome.students.dto.EnrollmentRequest
import com.pucetec_stevenjacome.students.dto.EnrollmentResponse
import com.pucetec_stevenjacome.students.dto.SubjectRequest
import com.pucetec_stevenjacome.students.services.EnrollmentService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class EnrollmentController(
    private val enrollmentService: EnrollmentService
) {


    @PostMapping("/api/enrollments")
    fun createEnrollment(
        @RequestBody
        request: EnrollmentRequest
    ): EnrollmentResponse {
        return enrollmentService.createEnrollment(request)
    }
}