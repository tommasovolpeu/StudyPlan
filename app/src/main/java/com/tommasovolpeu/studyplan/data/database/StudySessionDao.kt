package com.tommasovolpeu.studyplan.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.tommasovolpeu.studyplan.data.model.StudySession
import kotlinx.coroutines.flow.Flow

@Dao
interface StudySessionDao {
    @Insert
    suspend fun insertSession(session: StudySession)

    @Update
    suspend fun updateSession(session: StudySession)

    @Delete
    suspend fun deleteSession(session: StudySession)

    @Query("SELECT * FROM study_sessions WHERE examId = :examId ORDER BY date DESC")
    fun getSessionsByExam(examId: Int): Flow<List<StudySession>>

    @Query("SELECT * FROM study_sessions ORDER BY date DESC")
    fun getAllSessions(): Flow<List<StudySession>>

    @Query("SELECT SUM(durationMinutes) FROM study_sessions WHERE examId = :examId")
    fun getTotalMinutesByExam(examId: Int): Flow<Int>
}
