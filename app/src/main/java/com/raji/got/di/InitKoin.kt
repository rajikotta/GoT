package com.raji.got.di

import com.raji.got.data.GotRemoteDataSource
import com.raji.got.data.network.HttpClientFactory
import com.raji.got.presentation.CharacterListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single { HttpClientFactory.create() }
    single { GotRemoteDataSource(get()) }
    viewModelOf(::CharacterListViewModel)
}