package com.example.data

import kotlinx.coroutines.delay

class SamplePlacementAiRepository : PlacementAiRepository {

    override val isSampleMode: Boolean = true

    override suspend fun generateAptitudeQuestion(
        difficulty: DifficultyLevel,
        topic: AptitudeTopic,
        excludeIds: Set<String>
    ): Result<AptitudeQuestion> {
        delay(450)
        val filtered = SamplePlacementData.aptitudeBank.filter { q ->
            q.difficulty == difficulty && (topic == AptitudeTopic.ALL || q.topic == topic)
        }
        val pool = filtered.ifEmpty {
            SamplePlacementData.aptitudeBank.filter { it.difficulty == difficulty }
        }
        val fresh = pool.filterNot { it.id in excludeIds }
        val chosen = (fresh.ifEmpty { pool }).first()
        return Result.success(chosen)
    }

    override suspend fun explainCodingProblem(
        language: ProgrammingLanguage,
        problemTitle: String
    ): Result<CodingLesson> {
        delay(500)
        return Result.success(SamplePlacementData.buildCodingLesson(language, problemTitle))
    }

    override fun availableCodingProblems(): List<String> = SamplePlacementData.codingProblems

    override suspend fun generateInterviewQuestion(
        type: InterviewType,
        excludeIds: Set<String>
    ): Result<InterviewQuestion> {
        delay(400)
        val pool = SamplePlacementData.interviewQuestions.filter { it.type == type }
        val fresh = pool.filterNot { it.id in excludeIds }
        return Result.success((fresh.ifEmpty { pool }).first())
    }

    override suspend fun evaluateInterviewAnswer(
        question: InterviewQuestion,
        studentAnswer: String
    ): Result<InterviewFeedback> {
        delay(650)
        val cleaned = studentAnswer.trim()
        if (cleaned.length < 15) {
            return Result.failure(
                IllegalArgumentException("Please write at least a sentence or two (15+ characters) so we can review your answer.")
            )
        }

        val wordCount = cleaned.split(Regex("\\s+")).size
        val lower = cleaned.lowercase()
        val hasExample = listOf("example", "project", "built", "team", "result", "for instance", "like").any { it in lower }
        val hasStructure = listOf("first", "because", "therefore", "however", "difference", "while", "then").any { it in lower }

        val score = when {
            wordCount >= 40 && hasExample && hasStructure -> 9
            wordCount >= 28 && (hasExample || hasStructure) -> 8
            wordCount >= 18 -> 7
            else -> 6
        }

        val strengths = buildList {
            if (wordCount >= 25) add("Clear depth — your answer explains your thinking instead of giving a one-liner.")
            else add("Concise opening — easy for an interviewer to follow.")
            if (hasExample) add("Strong grounding with a concrete example or project reference.")
            if (hasStructure) add("Logical flow connecting ideas smoothly.")
            if (question.type == InterviewType.TECHNICAL && listOf("o(1)", "o(n)", "group by", "interface", "private", "data", "key").any { it in lower }) {
                add("Good use of accurate technical terminology.")
            }
        }

        val improvements = buildList {
            if (!hasExample) add("Add one real example (from a college project, lab, or internship) to make your answer memorable.")
            if (!hasStructure) add("Use clear transitions like 'First…', 'Specifically…', and 'As a result…' to keep it structured.")
            if (wordCount < 30) add("Expand slightly with the outcome or practical trade-off to show readiness.")
        }

        val modelAnswer = when (question.id) {
            "int_hr1" -> "I'm a final-year computer science student passionate about building reliable user-facing apps. Recently I built a campus placement tracker using SQL and Python that cut manual spreadsheet work for 120 students. I'm excited about this role because it lets me apply my problem-solving fundamentals to real production systems while learning from experienced engineers."
            "int_hr2" -> "During our semester capstone, one teammate fell ill a week before the demo (Situation/Task). I broke the remaining work into smaller daily milestones, handled the API integration tests myself, and ran quick 15-minute check-ins (Action). We shipped on time and earned the highest evaluation in our lab section (Result)."
            "int_hr3" -> "Early in college, I often jumped straight into coding before writing down edge cases. Now I spend the first five minutes listing inputs, constraints, and test cases before typing. That habit significantly improved my accuracy in timed coding contests."
            "int_tech1" -> "Abstraction hides unnecessary complexity and exposes only what an object does, typically using interfaces or abstract classes. Encapsulation bundles data and methods together and protects internal state using access modifiers like private with controlled getters/setters."
            "int_tech2" -> "WHERE filters individual rows before grouping happens, and it cannot use aggregate functions like COUNT or AVG. HAVING filters the groups created by GROUP BY using aggregate conditions, such as HAVING COUNT(*) > 5."
            else -> "A HashMap is ideal when you need fast O(1) average lookup by a unique key, such as counting frequencies or caching results. An array is better for compact, ordered index-based storage and lower memory overhead."
        }

        return Result.success(
            InterviewFeedback(
                scoreOutOfTen = score,
                verdict = when {
                    score >= 9 -> "Interview-Ready Response"
                    score >= 8 -> "Strong Answer"
                    score >= 7 -> "Solid Foundation"
                    else -> "Good Start — Needs More Detail"
                },
                strengths = strengths,
                improvements = improvements,
                modelAnswer = modelAnswer
            )
        )
    }

    override suspend fun generateStudyPlan(
        skillLevel: SkillLevel,
        role: TargetRole,
        dailyHours: Int
    ): Result<WeeklyStudyPlan> {
        delay(550)
        val roleFocus = when (role) {
            TargetRole.SOFTWARE_DEVELOPER -> listOf("Arrays & Strings", "Linked Lists & Stacks", "OOP & System Design Basics", "SQL Joins & DBMS", "Trees & Recursion", "OS & Networks Basics")
            TargetRole.DATA_ANALYST -> listOf("SQL Aggregations & Joins", "Excel Pivot Tables", "Python Pandas Cleaning", "Data Visualization (Power BI)", "Probability & Statistics", "Case Study Storytelling")
            TargetRole.AI_ML_ENGINEER -> listOf("Python & NumPy Vectors", "Linear Algebra & Stats", "Supervised ML Models", "Feature Engineering", "Neural Network Basics", "Model Evaluation Metrics")
            TargetRole.DATA_SCIENTIST -> listOf("Hypothesis Testing", "EDA with Pandas", "Regression & Classification", "SQL Window Functions", "A/B Testing Design", "End-to-End Case Practice")
        }

        val morningDuration = if (dailyHours <= 2) "45 min" else if (dailyHours <= 4) "1.5 hr" else "2 hr"
        val afternoonDuration = if (dailyHours <= 2) "45 min" else if (dailyHours <= 4) "1.5 hr" else "2 hr"
        val eveningDuration = if (dailyHours <= 2) "30 min" else if (dailyHours <= 4) "1 hr" else "2 hr"

        val paceNote = when (skillLevel) {
            SkillLevel.BEGINNER -> "focus on fundamentals and step-by-step clarity"
            SkillLevel.INTERMEDIATE -> "balance timed drills with project polish"
            SkillLevel.ADVANCED -> "prioritize mock rounds, speed, and edge cases"
        }

        val days = listOf(
            DaySchedule(
                dayName = "Monday",
                theme = "Foundations & Speed",
                tasks = listOf(
                    StudyTask("mon_1", "Morning", "Quantitative Aptitude", "Percentages, ratios & mental shortcuts", morningDuration),
                    StudyTask("mon_2", "Afternoon", roleFocus[0], "Core concepts + 3 practice problems", afternoonDuration),
                    StudyTask("mon_3", "Evening", "Resume Polish", "Quantify 1 project impact metric", eveningDuration)
                )
            ),
            DaySchedule(
                dayName = "Tuesday",
                theme = "Core Technical Depth",
                tasks = listOf(
                    StudyTask("tue_1", "Morning", "Logical Reasoning", "Number series, coding-decoding & patterns", morningDuration),
                    StudyTask("tue_2", "Afternoon", roleFocus[1], "Hands-on implementation + dry run notes", afternoonDuration),
                    StudyTask("tue_3", "Evening", "HR Prep", "Draft 60-second 'Tell me about yourself'", eveningDuration)
                )
            ),
            DaySchedule(
                dayName = "Wednesday",
                theme = "Database & Theory",
                tasks = listOf(
                    StudyTask("wed_1", "Morning", "Verbal Ability", "Reading comprehension & grammar drills", morningDuration),
                    StudyTask("wed_2", "Afternoon", roleFocus[2], "Concept summary sheet + flashcards", afternoonDuration),
                    StudyTask("wed_3", "Evening", "Mock Quiz", "15 timed aptitude questions", eveningDuration)
                )
            ),
            DaySchedule(
                dayName = "Thursday",
                theme = "Applied Problem Solving",
                tasks = listOf(
                    StudyTask("thu_1", "Morning", "Data Interpretation", "Tables, bar graphs & percentage change", morningDuration),
                    StudyTask("thu_2", "Afternoon", roleFocus[3], "Timed query/coding drill + complexity review", afternoonDuration),
                    StudyTask("thu_3", "Evening", "Portfolio Check", "Clean README & demo screenshots on GitHub", eveningDuration)
                )
            ),
            DaySchedule(
                dayName = "Friday",
                theme = "Interview Readiness",
                tasks = listOf(
                    StudyTask("fri_1", "Morning", "Aptitude Weak Spots", "Review mistakes logged Mon–Thu", morningDuration),
                    StudyTask("fri_2", "Afternoon", roleFocus[4], "Build or explain one key module aloud", afternoonDuration),
                    StudyTask("fri_3", "Evening", "STAR Behavioral Prep", "Write 2 team conflict & leadership stories", eveningDuration)
                )
            ),
            DaySchedule(
                dayName = "Saturday",
                theme = "Full Simulation Day",
                tasks = listOf(
                    StudyTask("sat_1", "Morning", "Online Assessment Sim", "45-min aptitude + coding test simulation", morningDuration),
                    StudyTask("sat_2", "Afternoon", roleFocus[5], "Deep dive into common interview traps", afternoonDuration),
                    StudyTask("sat_3", "Evening", "Peer Mock Interview", "Practice 5 technical + 3 HR answers aloud", eveningDuration)
                )
            ),
            DaySchedule(
                dayName = "Sunday",
                theme = "Light Review & Reset",
                tasks = listOf(
                    StudyTask("sun_1", "Morning", "Mistake Notebook", "Re-solve 5 toughest questions from this week", morningDuration),
                    StudyTask("sun_2", "Afternoon", "Company Research", "Shortlist 3 target recruiters & JD keywords", afternoonDuration),
                    StudyTask("sun_3", "Evening", "Plan Next Week", "Reset checklist & rest early", eveningDuration)
                )
            )
        )

        return Result.success(
            WeeklyStudyPlan(
                role = role,
                skillLevel = skillLevel,
                dailyHours = dailyHours,
                weeklyGoal = "${skillLevel.label} ${role.label} plan ($dailyHours hrs/day) — $paceNote.",
                days = days
            )
        )
    }

    override suspend fun generateCareerGuide(role: TargetRole): Result<CareerRoadmap> {
        delay(420)
        val roadmap = when (role) {
            TargetRole.DATA_ANALYST -> CareerRoadmap(
                role = role,
                overview = "Turn raw business datasets into clear dashboards, metrics, and actionable decisions for product and ops teams.",
                coreSkills = listOf(
                    "SQL (Joins, GROUP BY, CTEs, Window Functions)",
                    "Statistics (Mean/Median, Variance, Probability, A/B testing)",
                    "Data Cleaning & Exploratory Data Analysis (EDA)",
                    "KPI Design & Business Storytelling"
                ),
                toolsAndTech = listOf("Excel / Google Sheets", "Power BI or Tableau", "Python (Pandas, Matplotlib)", "MySQL / PostgreSQL"),
                projectIdeas = listOf(
                    "E-Commerce Sales & Cohort Retention Dashboard",
                    "College Placement Trends Analyzer with SQL + Power BI",
                    "Customer Churn Root-Cause Report"
                ),
                interviewFocus = listOf("Live SQL query writing", "Explaining dashboard business impact", "Guesstimates & metric drop analysis"),
                averagePackageHint = "Campus entry band varies widely by location & company tier",
                nextMilestone = "Complete 25 SQL join/window problems and publish 1 interactive dashboard."
            )
            TargetRole.SOFTWARE_DEVELOPER -> CareerRoadmap(
                role = role,
                overview = "Design, build, test, and maintain reliable software applications, APIs, and scalable backend or mobile systems.",
                coreSkills = listOf(
                    "Data Structures & Algorithms (Arrays, Hashing, Trees, Graphs)",
                    "Object-Oriented Programming & Clean Code Principles",
                    "REST APIs, Databases (SQL/NoSQL) & Version Control (Git)",
                    "OS, Computer Networks & Debugging Fundamentals"
                ),
                toolsAndTech = listOf("Java / Python / C++", "Git & GitHub", "Android / Web Frameworks", "Docker & Unit Testing"),
                projectIdeas = listOf(
                    "Full-Stack Campus Placement Portal with Auth",
                    "Expense Splitter App with Clean Architecture",
                    "URL Shortener API with Caching & Analytics"
                ),
                interviewFocus = listOf("Timed DSA problem solving", "Deep dive into 1–2 resume projects", "Core CS theory (OOP, DBMS, OS)"),
                averagePackageHint = "Broad entry opportunities across product, SaaS, and IT services",
                nextMilestone = "Solve 50 core DSA problems and polish 2 deployed projects with tests."
            )
            TargetRole.AI_ML_ENGINEER -> CareerRoadmap(
                role = role,
                overview = "Train, optimize, evaluate, and deploy machine learning and generative AI models into production products.",
                coreSkills = listOf(
                    "Python Programming & Vectorized Math (NumPy)",
                    "Linear Algebra, Calculus Basics & Probability",
                    "Supervised/Unsupervised ML & Model Evaluation",
                    "Deep Learning, Prompt Engineering & Model Deployment"
                ),
                toolsAndTech = listOf("PyTorch / TensorFlow", "scikit-learn", "Hugging Face", "FastAPI & Cloud Deployment"),
                projectIdeas = listOf(
                    "Resume-to-Job Semantic Matcher with Embeddings",
                    "Image Defect Classifier with Evaluation Dashboard",
                    "RAG Study Assistant over Lecture PDFs"
                ),
                interviewFocus = listOf("Bias-variance tradeoff & overfitting", "Choosing precision vs recall", "Python coding + model deployment pipeline"),
                averagePackageHint = "High-growth specialization favoring strong projects and coding skill",
                nextMilestone = "Train, evaluate, and serve 1 end-to-end ML model behind a clean API."
            )
            TargetRole.DATA_SCIENTIST -> CareerRoadmap(
                role = role,
                overview = "Combine statistical modeling, experimentation, and machine learning to uncover predictive insights from complex data.",
                coreSkills = listOf(
                    "Inferential Statistics & Hypothesis Testing",
                    "Feature Engineering & Predictive Modeling",
                    "SQL Analytics & Data Wrangling at Scale",
                    "Communicating Model Insights to Non-Technical Leaders"
                ),
                toolsAndTech = listOf("Python (Pandas, SciPy, scikit-learn)", "R or SQL", "Jupyter Notebooks", "Tableau / Seaborn"),
                projectIdeas = listOf(
                    "Dynamic Pricing Demand Forecast Model",
                    "A/B Experimentation Simulator for Checkout Flows",
                    "Credit Risk Scoring Pipeline with SHAP Explainability"
                ),
                interviewFocus = listOf("Probability & statistics puzzles", "Experiment design & p-value interpretation", "End-to-end ML case study"),
                averagePackageHint = "Often blends analytics & ML roles for high-performing campus grads",
                nextMilestone = "Document 1 reproducible notebook explaining feature choices & metrics."
            )
        }
        return Result.success(roadmap)
    }
}
