package com.example.data

object CourseRepository {
    val modules: List<CourseModule> = foundationModules() + advancedModules()

    val allLessons: List<Lesson> = modules.flatMap { it.lessons }

    fun getLessonById(id: String): Lesson? = allLessons.find { it.id == id }

    val researchMilestones: List<ResearchMilestone> = defaultResearchMilestones()

    val glossaryTerms: List<GlossaryTerm> = defaultGlossaryTerms()

    val videoLessons: List<AiVideoLesson> = defaultVideoLessons()
}
