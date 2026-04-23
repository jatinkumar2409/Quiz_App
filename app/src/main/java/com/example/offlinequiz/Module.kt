package com.example.offlinequiz

import com.example.offlinequiz.data.model.impls.QuizImplementations
import com.example.offlinequiz.domain.repository.QuizRepository
import com.example.offlinequiz.ui.screens.QuizViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val module = module {
    single<QuizRepository> {
        QuizImplementations(get())
    }
    viewModel {
        QuizViewModel(get())
    }
}