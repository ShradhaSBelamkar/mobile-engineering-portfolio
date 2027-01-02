package com.example.portfolio.di

import com.example.portfolio.ui.ArticleViewModel
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AppModule::class])
interface AppComponent {
    fun articleViewModel(): ArticleViewModel
}
