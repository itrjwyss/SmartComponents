package com.itrjwyss.smart.di

import com.itrjwyss.smart.presentation.LoginViewModel
import com.itrjwyss.smart.presentation.MainViewModel
import org.koin.dsl.module

val presentationModule = module {
    single { MainViewModel(get()) }
    single { LoginViewModel(get(), get()) }
}
