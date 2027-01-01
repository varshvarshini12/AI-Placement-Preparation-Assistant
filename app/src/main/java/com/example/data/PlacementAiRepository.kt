package com.example.data

/**
 * Single AI abstraction layer for PlacementMate AI.
 * Currently backed by [SamplePlacementAiRepository] because Firebase setup was declined.
 * When Firebase AI Logic is enabled, swap in a `FirebaseAiRepository` implementing this interface.
 */
interface PlacementAiRepository {
    val isSampleMode: Boolean

    suspend fun generateAptitudeQuestion(
        difficulty: DifficultyLevel,
        topic: AptitudeTopic,
        excludeIds: Set<String> = emptySet()
    ): Result<AptitudeQuestion>

    suspend fun explainCodingProblem(
        language: ProgrammingLanguage,
        problemTitle: String
    ): Result<CodingLesson>

    fun availableCodingProblems(): List<String>

    suspend fun generateInterviewQuestion(
        type: InterviewType,
        excludeIds: Set<String> = emptySet()
    ): Result<InterviewQuestion>

    suspend fun evaluateInterviewAnswer(
        question: InterviewQuestion,
        studentAnswer: String
    ): Result<InterviewFeedback>

    suspend fun generateStudyPlan(
        skillLevel: SkillLevel,
        role: TargetRole,
        dailyHours: Int
    ): Result<WeeklyStudyPlan>

    suspend fun generateCareerGuide(
        role: TargetRole
    ): Result<CareerRoadmap>
}
