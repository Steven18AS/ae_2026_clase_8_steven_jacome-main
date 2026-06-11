package com.pucetec_stevenjacome.students.services

import com.pucetec_stevenjacome.students.dto.StudentRequest
import com.pucetec_stevenjacome.students.dto.StudentResponse
import com.pucetec_stevenjacome.students.entities.Student
import com.pucetec_stevenjacome.students.mappers.toEntity
import com.pucetec_stevenjacome.students.mappers.toResponse
import com.pucetec_stevenjacome.students.repositories.StudentRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class StudentService(
    private val studentRepository: StudentRepository
) {
    private val logger = LoggerFactory.getLogger(StudentService::class.java)

    fun createStudent(request: StudentRequest): StudentResponse {
        logger.info("Creating Student ${request.name}")

        logger.info("Validating request ${request.name}... checking email")
        val emailExists = studentRepository.existsByEmail(request.email)

        if (emailExists) {

            throw RuntimeException("Email already exists")
        }

        val studentToSave = request.toEntity()

        val savedStudent = studentRepository.save(studentToSave)
        logger.info("Save student with id ${savedStudent.id}")


        return savedStudent.toResponse()
    }

    fun getAllStudents(): List<StudentResponse> {
        logger.info("Getting all students")

        val saveStudents = studentRepository.findAll()

        return saveStudents.map {
            StudentResponse(
                id = it.id,
                name = it.name,
                email = it.email
            )
        }
    }

    fun getStudentById(id: Long): StudentResponse {
        logger.info("Getting student with id: $id")
        val student = studentRepository.findById(id)
            .orElseThrow { RuntimeException("Student with id $id not found") }
        return student.toResponse()
    }
}