
package com.sslwireless.rickandmorty.di

import androidx.room.Room
import com.sslwireless.rickandmorty.data.local.CharacterDatabase
import com.sslwireless.rickandmorty.data.local.dao.CharacterDao
import com.sslwireless.rickandmorty.data.preferences.PreferencesManager
import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import com.sslwireless.rickandmorty.data.repository.FavoriteRepository
import com.sslwireless.rickandmorty.presentation.viewmodel.CharacterDetailsViewModel
import com.sslwireless.rickandmorty.presentation.viewmodel.CharacterViewModel
import com.sslwireless.rickandmorty.presentation.viewmodel.FavoriteViewModel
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

    // Character Repository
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

    // Room Database
    single {
        Room.databaseBuilder(
            androidContext(),
            CharacterDatabase::class.java,
            "rick_and_morty_database"
        ).build()
    }

    // Character DAO
    single<CharacterDao> {
        get<CharacterDatabase>().characterDao()
    }

    // Favorite Repository
    single {
        FavoriteRepository(get())
    }

    // Favorite ViewModel
    viewModel {
        FavoriteViewModel(get())
    }

    // Character ViewModel - Paging 3
    viewModel {
        CharacterViewModel(get())
    }

    // Character Details ViewModel
    viewModel {
        CharacterDetailsViewModel(get())
    }
}
