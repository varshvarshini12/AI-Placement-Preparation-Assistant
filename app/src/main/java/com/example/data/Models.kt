package com.example.data

enum class AppDestination(val route: String) {
    Dashboard("dashboard"),
    Aptitude("aptitude"),
    Coding("coding"),
    Interview("interview"),
    StudyPlanner("study_planner"),
    CareerGuide("career_guide")
}

sealed interface UiState<out T> {
    data object Idle : UiState<Nothing>
    data class Loading(val message: String) : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

enum class DifficultyLevel(val label: String) {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard")
}

enum class AptitudeTopic(val label: String) {
    ALL("Mixed"),
    QUANT("Quantitative"),
    LOGICAL("Logical"),
    VERBAL("Verbal")
}

data class AptitudeQuestion(
    val id: String,
    val topic: AptitudeTopic,
    val difficulty: DifficultyLevel,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val shortcutTip: String
)

enum class ProgrammingLanguage(val label: String, val extension: String) {
    C("C", "c"),
    PYTHON("Python", "py"),
    JAVA("Java", "java")
}

data class CodingLesson(
    val id: String,
    val problemTitle: String,
    val language: ProgrammingLanguage,
    val difficulty: DifficultyLevel,
    val summary: String,
    val steps: List<String>,
    val code: String,
    val sampleOutput: String,
    val timeComplexity: String,
    val spaceComplexity: String,
    val commonMistake: String
)

enum class InterviewType(val label: String) {
    HR("HR"),
    TECHNICAL("Technical")
}

data class InterviewQuestion(
    val id: String,
    val type: InterviewType,
    val category: String,
    val prompt: String,
    val hint: String,
    val sampleKeyPoints: List<String>
)

data class InterviewFeedback(
    val scoreOutOfTen: Int,
    val verdict: String,
    val strengths: List<String>,
    val improvements: List<String>,
    val modelAnswer: String
)

enum class SkillLevel(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

enum class TargetRole(val label: String, val shortLabel: String) {
    SOFTWARE_DEVELOPER("Software Developer", "SDE"),
    DATA_ANALYST("Data Analyst", "Analyst"),
    AI_ML_ENGINEER("AI/ML Engineer", "AI/ML"),
    DATA_SCIENTIST("Data Scientist", "Data Sci")
}

data class StudyTask(
    val id: String,
    val slot: String,
    val topic: String,
    val focusArea: String,
    val duration: String
)

data class DaySchedule(
    val dayName: String,
    val theme: String,
    val tasks: List<StudyTask>
)

data class WeeklyStudyPlan(
    val role: TargetRole,
    val skillLevel: SkillLevel,
    val dailyHours: Int,
    val weeklyGoal: String,
    val days: List<DaySchedule>
)

data class CareerRoadmap(
    val role: TargetRole,
    val overview: String,
    val coreSkills: List<String>,
    val toolsAndTech: List<String>,
    val projectIdeas: List<String>,
    val interviewFocus: List<String>,
    val averagePackageHint: String,
    val nextMilestone: String
)

data class PlacementStats(
    val aptitudeAnswered: Int = 0,
    val aptitudeCorrect: Int = 0,
    val codingLessonsViewed: Int = 0,
    val interviewAttempts: Int = 0,
    val plannerTasksCompleted: Int = 0,
    val plannerTasksTotal: Int = 0
)
