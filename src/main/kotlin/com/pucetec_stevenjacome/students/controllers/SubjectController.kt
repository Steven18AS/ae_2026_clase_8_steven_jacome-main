package com.pucetec_stevenjacome.students.controllers

import com.pucetec_stevenjacome.students.dto.SubjectRequest
import com.pucetec_stevenjacome.students.dto.SubjectResponse
import com.pucetec_stevenjacome.students.services.SubjectService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController


@RestController
class SubjectController(
    private val subjectService: SubjectService
) {

    @PostMapping("/api/subjects")
    fun createSubject(
        @RequestBody
        request: SubjectRequest
    ): SubjectResponse {
        return subjectService.createSubject(request)
    }
}