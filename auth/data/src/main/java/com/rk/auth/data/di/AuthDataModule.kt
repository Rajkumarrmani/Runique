package com.rk.auth.data.di

import com.rk.auth.data.EmailPatternValidator
import com.rk.auth.domain.PatternValidator
import com.rk.auth.domain.UserDataValidator
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val authDataModule = module {
    single<PatternValidator> {
        EmailPatternValidator
    }

    singleOf(::UserDataValidator)
}