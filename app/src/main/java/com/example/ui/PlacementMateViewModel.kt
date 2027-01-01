package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDestination
import com.example.data.AptitudeQuestion
import com.example.data.AptitudeTopic
import com.example.data.CareerRoadmap
import com.example.data.CodingLesson
import com.example.data.DifficultyLevel
import com.example.data.InterviewFeedback
import com.example.data.InterviewQuestion
import com.example.data.InterviewType
import com.example.data.PlacementAiRepository
import com.example.data.PlacementStats
import com.example.data.ProgrammingLanguage
import com.example.data.SamplePlacementAiRepository
import com.example.data.SkillLevel
import com.example.data.TargetRole
import com.example.data.UiState
import com.example.data.WeeklyStudyPlan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PlacementMateViewModel(
    private val repository: PlacementAiRepository = SamplePlacementAiRepository()
) : ViewModel() {

    val isSampleMode: Boolean = repository.isSampleMode

    private val _currentDestination = MutableStateFlow(AppDestination.Dashboard)
    val currentDestination: StateFlow<AppDestination> = _currentDestination.asStateFlow()

    private val _backStack = MutableStateFlow<List<AppDestination>>(emptyList())

    private val _stats = MutableStateFlow(PlacementStats())
    val stats: StateFlow<PlacementStats> = _stats.asStateFlow()

    // 1. Aptitude Assistant state
    private val _aptitudeDifficulty = MutableStateFlow(DifficultyLevel.EASY)
    val aptitudeDifficulty: StateFlow<DifficultyLevel> = _aptitudeDifficulty.asStateFlow()

    private val _aptitudeTopic = MutableStateFlow(AptitudeTopic.ALL)
    val aptitudeTopic: StateFlow<AptitudeTopic> = _aptitudeTopic.asStateFlow()

    private val _aptitudeState = MutableStateFlow<UiState<AptitudeQuestion>>(UiState.Idle)
    val aptitudeState: StateFlow<UiState<AptitudeQuestion>> = _aptitudeState.asStateFlow()

    private val _selectedOptionIndex = MutableStateFlow<Int?>(null)
    val selectedOptionIndex: StateFlow<Int?> = _selectedOptionIndex.asStateFlow()

    private val seenAptitudeIds = mutableSetOf<String>()

    // 2. Coding Assistant state
    val codingProblems: List<String> = repository.availableCodingProblems()

    private val _selectedLanguage = MutableStateFlow(ProgrammingLanguage.PYTHON)
    val selectedLanguage: StateFlow<ProgrammingLanguage> = _selectedLanguage.asStateFlow()

    private val _selectedProblem = MutableStateFlow(codingProblems.first())
    val selectedProblem: StateFlow<String> = _selectedProblem.asStateFlow()

    private val _customCodingQuery = MutableStateFlow("")
    val customCodingQuery: StateFlow<String> = _customCodingQuery.asStateFlow()

    private val _codingState = MutableStateFlow<UiState<CodingLesson>>(UiState.Idle)
    val codingState: StateFlow<UiState<CodingLesson>> = _codingState.asStateFlow()

    // 3. Interview Coach state
    private val _interviewType = MutableStateFlow(InterviewType.HR)
    val interviewType: StateFlow<InterviewType> = _interviewType.asStateFlow()

    private val _interviewQuestionState = MutableStateFlow<UiState<InterviewQuestion>>(UiState.Idle)
    val interviewQuestionState: StateFlow<UiState<InterviewQuestion>> = _interviewQuestionState.asStateFlow()

    private val _studentAnswer = MutableStateFlow("")
    val studentAnswer: StateFlow<String> = _studentAnswer.asStateFlow()

    private val _feedbackState = MutableStateFlow<UiState<InterviewFeedback>>(UiState.Idle)
    val feedbackState: StateFlow<UiState<InterviewFeedback>> = _feedbackState.asStateFlow()

    private val seenInterviewIds = mutableSetOf<String>()

    // 4. Study Planner state
    private val _skillLevel = MutableStateFlow(SkillLevel.BEGINNER)
    val skillLevel: StateFlow<SkillLevel> = _skillLevel.asStateFlow()

    private val _plannerRole = MutableStateFlow(TargetRole.SOFTWARE_DEVELOPER)
    val plannerRole: StateFlow<TargetRole> = _plannerRole.asStateFlow()

    private val _dailyHours = MutableStateFlow(4)
    val dailyHours: StateFlow<Int> = _dailyHours.asStateFlow()

    private val _studyPlanState = MutableStateFlow<UiState<WeeklyStudyPlan>>(UiState.Idle)
    val studyPlanState: StateFlow<UiState<WeeklyStudyPlan>> = _studyPlanState.asStateFlow()

    private val _completedTaskIds = MutableStateFlow<Set<String>>(emptySet())
    val completedTaskIds: StateFlow<Set<String>> = _completedTaskIds.asStateFlow()

    // 5. Career Guide state
    private val _selectedCareerRole = MutableStateFlow(TargetRole.SOFTWARE_DEVELOPER)
    val selectedCareerRole: StateFlow<TargetRole> = _selectedCareerRole.asStateFlow()

    private val _careerGuideState = MutableStateFlow<UiState<CareerRoadmap>>(UiState.Idle)
    val careerGuideState: StateFlow<UiState<CareerRoadmap>> = _careerGuideState.asStateFlow()

    init {
        generateAptitudeQuestion()
        explainCodingProblem()
        generateInterviewQuestion()
        generateStudyPlan()
        loadCareerGuide(TargetRole.SOFTWARE_DEVELOPER)
    }

    fun navigateTo(destination: AppDestination) {
        if (destination == _currentDestination.value) return
        if (destination == AppDestination.Dashboard) {
            _backStack.value = emptyList()
        } else {
            _backStack.update { stack ->
                if (_currentDestination.value == AppDestination.Dashboard) {
                    listOf(AppDestination.Dashboard)
                } else {
                    stack + _currentDestination.value
                }
            }
        }
        _currentDestination.value = destination
    }

    fun navigateBack(): Boolean {
        val stack = _backStack.value
        return if (_currentDestination.value != AppDestination.Dashboard) {
            val previous = stack.lastOrNull() ?: AppDestination.Dashboard
            _backStack.value = if (stack.isNotEmpty()) stack.dropLast(1) else emptyList()
            _currentDestination.value = previous
            true
        } else {
            false
        }
    }

    // --- Aptitude Assistant ---
    fun setAptitudeDifficulty(level: DifficultyLevel) {
        if (_aptitudeDifficulty.value == level) return
        _aptitudeDifficulty.value = level
        generateAptitudeQuestion()
    }

    fun setAptitudeTopic(topic: AptitudeTopic) {
        if (_aptitudeTopic.value == topic) return
        _aptitudeTopic.value = topic
        generateAptitudeQuestion()
    }

    fun generateAptitudeQuestion() {
        viewModelScope.launch {
            _selectedOptionIndex.value = null
            _aptitudeState.value = UiState.Loading("Generating ${_aptitudeDifficulty.value.label.lowercase()} aptitude question…")
            try {
                val result = repository.generateAptitudeQuestion(
                    difficulty = _aptitudeDifficulty.value,
                    topic = _aptitudeTopic.value,
                    excludeIds = seenAptitudeIds
                )
                result.fold(
                    onSuccess = { q ->
                        seenAptitudeIds.add(q.id)
                        if (seenAptitudeIds.size > 10) seenAptitudeIds.clear()
                        _aptitudeState.value = UiState.Success(q)
                    },
                    onFailure = { e ->
                        _aptitudeState.value = UiState.Error(e.message ?: "Could not generate a question.")
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _aptitudeState.value = UiState.Error(e.message ?: "Unexpected error loading question.")
            }
        }
    }

    fun selectAptitudeOption(index: Int) {
        if (_selectedOptionIndex.value != null) return
        val current = (_aptitudeState.value as? UiState.Success)?.data ?: return
        _selectedOptionIndex.value = index
        val isCorrect = index == current.correctIndex
        _stats.update { s ->
            s.copy(
                aptitudeAnswered = s.aptitudeAnswered + 1,
                aptitudeCorrect = s.aptitudeCorrect + if (isCorrect) 1 else 0
            )
        }
    }

    // --- Coding Assistant ---
    fun setProgrammingLanguage(language: ProgrammingLanguage) {
        if (_selectedLanguage.value == language) return
        _selectedLanguage.value = language
        explainCodingProblem()
    }

    fun selectCodingProblem(problemTitle: String) {
        _selectedProblem.value = problemTitle
        _customCodingQuery.value = ""
        explainCodingProblem()
    }

    fun updateCustomCodingQuery(text: String) {
        _customCodingQuery.value = text
    }

    fun explainCodingProblem() {
        val problem = _customCodingQuery.value.trim().ifEmpty { _selectedProblem.value }
        viewModelScope.launch {
            _codingState.value = UiState.Loading("Preparing ${_selectedLanguage.value.label} walkthrough for \"$problem\"…")
            try {
                val result = repository.explainCodingProblem(_selectedLanguage.value, problem)
                result.fold(
                    onSuccess = { lesson ->
                        _codingState.value = UiState.Success(lesson)
                        _stats.update { it.copy(codingLessonsViewed = it.codingLessonsViewed + 1) }
                    },
                    onFailure = { e ->
                        _codingState.value = UiState.Error(e.message ?: "Could not explain this problem.")
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _codingState.value = UiState.Error(e.message ?: "Unexpected error explaining problem.")
            }
        }
    }

    // --- Interview Coach ---
    fun setInterviewType(type: InterviewType) {
        if (_interviewType.value == type) return
        _interviewType.value = type
        generateInterviewQuestion()
    }

    fun updateStudentAnswer(text: String) {
        _studentAnswer.value = text
    }

    fun generateInterviewQuestion() {
        viewModelScope.launch {
            _studentAnswer.value = ""
            _feedbackState.value = UiState.Idle
            _interviewQuestionState.value = UiState.Loading("Preparing ${_interviewType.value.label} interview question…")
            try {
                val result = repository.generateInterviewQuestion(_interviewType.value, seenInterviewIds)
                result.fold(
                    onSuccess = { q ->
                        seenInterviewIds.add(q.id)
                        if (seenInterviewIds.size > 5) seenInterviewIds.clear()
                        _interviewQuestionState.value = UiState.Success(q)
                    },
                    onFailure = { e ->
                        _interviewQuestionState.value = UiState.Error(e.message ?: "Could not generate an interview question.")
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _interviewQuestionState.value = UiState.Error(e.message ?: "Unexpected error generating question.")
            }
        }
    }

    fun submitInterviewAnswer() {
        val question = (_interviewQuestionState.value as? UiState.Success)?.data ?: return
        viewModelScope.launch {
            _feedbackState.value = UiState.Loading("Evaluating your response…")
            try {
                val result = repository.evaluateInterviewAnswer(question, _studentAnswer.value)
                result.fold(
                    onSuccess = { feedback ->
                        _feedbackState.value = UiState.Success(feedback)
                        _stats.update { it.copy(interviewAttempts = it.interviewAttempts + 1) }
                    },
                    onFailure = { e ->
                        _feedbackState.value = UiState.Error(e.message ?: "Please enter a fuller answer to get feedback.")
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _feedbackState.value = UiState.Error(e.message ?: "Could not evaluate answer.")
            }
        }
    }

    // --- Study Planner ---
    fun setSkillLevel(level: SkillLevel) {
        _skillLevel.value = level
    }

    fun setPlannerRole(role: TargetRole) {
        _plannerRole.value = role
    }

    fun setDailyHours(hours: Int) {
        _dailyHours.value = hours.coerceIn(2, 6)
    }

    fun generateStudyPlan() {
        viewModelScope.launch {
            _studyPlanState.value = UiState.Loading("Building weekly ${_plannerRole.value.label} timetable…")
            try {
                val result = repository.generateStudyPlan(
                    skillLevel = _skillLevel.value,
                    role = _plannerRole.value,
                    dailyHours = _dailyHours.value
                )
                result.fold(
                    onSuccess = { plan ->
                        _completedTaskIds.value = emptySet()
                        val total = plan.days.sumOf { it.tasks.size }
                        _stats.update { it.copy(plannerTasksCompleted = 0, plannerTasksTotal = total) }
                        _studyPlanState.value = UiState.Success(plan)
                    },
                    onFailure = { e ->
                        _studyPlanState.value = UiState.Error(e.message ?: "Could not generate study plan.")
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _studyPlanState.value = UiState.Error(e.message ?: "Unexpected error generating timetable.")
            }
        }
    }

    fun toggleTaskComplete(taskId: String) {
        _completedTaskIds.update { current ->
            val updated = if (taskId in current) current - taskId else current + taskId
            _stats.update { it.copy(plannerTasksCompleted = updated.size) }
            updated
        }
    }

    // --- Career Guide ---
    fun loadCareerGuide(role: TargetRole) {
        _selectedCareerRole.value = role
        viewModelScope.launch {
            _careerGuideState.value = UiState.Loading("Loading ${role.label} skill roadmap…")
            try {
                val result = repository.generateCareerGuide(role)
                result.fold(
                    onSuccess = { guide ->
                        _careerGuideState.value = UiState.Success(guide)
                    },
                    onFailure = { e ->
                        _careerGuideState.value = UiState.Error(e.message ?: "Could not load career guide.")
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _careerGuideState.value = UiState.Error(e.message ?: "Unexpected error loading roadmap.")
            }
        }
    }
}
