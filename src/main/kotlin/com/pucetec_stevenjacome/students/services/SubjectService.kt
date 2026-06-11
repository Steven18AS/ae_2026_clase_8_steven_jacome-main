package com.pucetec_stevenjacome.students.services


import com.pucetec_stevenjacome.students.dto.SubjectRequest
import com.pucetec_stevenjacome.students.dto.SubjectResponse
import com.pucetec_stevenjacome.students.entities.Subject
import com.pucetec_stevenjacome.students.exceptions.ProfessorNotFound
import com.pucetec_stevenjacome.students.mappers.toResponse
import com.pucetec_stevenjacome.students.repositories.ProfessorRepository
import com.pucetec_stevenjacome.students.repositories.SubjectRepository
import org.springframework.stereotype.Service

@Service
class SubjectService (
    private val professorRepository: ProfessorRepository,
    private val subjectRepository: SubjectRepository
) {
    fun createSubject(
        request: SubjectRequest
    ): SubjectResponse {
        val professor =professorRepository.findById(request.professorId).orElseThrow {
            ProfessorNotFound("Profesor no encontrado: ${request.professorId}")
        }

        val subjectEntity = Subject(
            name = request.name,
            code = request.code,
            professor = professor
        )

        val savedSubject = subjectRepository.save(subjectEntity)
        return savedSubject.toResponse()
    }
}