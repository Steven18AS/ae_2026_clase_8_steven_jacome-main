package com.pucetec_stevenjacome.students.services

import com.pucetec_stevenjacome.students.dto.EnrollmentRequest
import com.pucetec_stevenjacome.students.dto.EnrollmentResponse
import com.pucetec_stevenjacome.students.entities.Enrollment
import com.pucetec_stevenjacome.students.exceptions.StudentNotFoundException
import com.pucetec_stevenjacome.students.mappers.toResponse
import com.pucetec_stevenjacome.students.repositories.EnrollmentRepository
import com.pucetec_stevenjacome.students.repositories.ProfessorRepository
import com.pucetec_stevenjacome.students.repositories.StudentRepository
import com.pucetec_stevenjacome.students.repositories.SubjectRepository
import org.springframework.stereotype.Service

@Service
class EnrollmentService (
    private val studentRepository: StudentRepository,
    private val subjectRepository: SubjectRepository,
    private val enrollmentRepository: EnrollmentRepository
){
    fun createEnrollment(enrollmentRequest: EnrollmentRequest): EnrollmentResponse {
        val studentEntity = studentRepository.findById(enrollmentRequest.studentId).orElseThrow{
            StudentNotFoundException("Student not found")
        }

        val subjectEntity = subjectRepository.findById(enrollmentRequest.subjectId).orElseThrow{
            StudentNotFoundException("Subject not found")
        }

        val enrollment = Enrollment(
            student = studentEntity,
            subject = subjectEntity,
            status = "ACTIVE"
        )

        return enrollmentRepository.save(enrollment).toResponse()
    }
}