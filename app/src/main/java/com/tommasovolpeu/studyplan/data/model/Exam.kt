package com.tommasovolpeu.studyplan.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "exams")
data class Exam(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val subjectId: Int,
    val examName: String,
    val examDate: LocalDate,
    val estimatedHours: Int,
    val completedHours: Int = 0,
    val notes: String = "",
    val status: ExamStatus = ExamStatus.PLANNED
)

enum class ExamStatus {
    PLANNED, IN_PROGRESS, COMPLETED, CANCELLED
}
