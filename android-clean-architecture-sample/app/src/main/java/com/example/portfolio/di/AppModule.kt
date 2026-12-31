package com.example.portfolio.di

import android.content.Context
import androidx.room.Room
import com.example.portfolio.data.*
import com.example.portfolio.domain.ArticleRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides @Singleton fun api(): ArticleApi = Retrofit.Builder()
        .baseUrl("https://example.com/api/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build().create(ArticleApi::class.java)

    @Provides @Singleton fun repository(api: ArticleApi, dao: ArticleDao): ArticleRepository =
        ArticleRepositoryImpl(api, dao)
}
