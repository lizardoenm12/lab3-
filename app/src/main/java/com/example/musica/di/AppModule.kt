package com.example.musica.di


import com.example.musica.data.repository.FuenteDeDatos
import com.example.musica.ui.viewmodel.HomeVewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FuenteDeDatos() }
    viewModel { HomeVewModel(get()) }
}
