
package com.sslwireless.rickandmorty.di

import android.content.Context
import com.sslwireless.rickandmorty.data.preferences.PreferencesManager
import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import com.sslwireless.rickandmorty.presentation.viewmodel.SettingsViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {

    // Retrofit instance
    single {
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // API service
    single<CharacterApiService> {
        get<Retrofit>().create(CharacterApiService::class.java)
    }

    // Repository
    single {
        CharacterRepository(get())
    }

    // Preferences Manager
    single {
        PreferencesManager(androidContext())
    }

    // Settings ViewModel
    viewModel {
        SettingsViewModel(get())
    }
}
