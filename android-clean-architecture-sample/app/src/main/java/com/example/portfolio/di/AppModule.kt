package com.example.portfolio.di

import android.content.Context
import androidx.room.Room
import com.example.portfolio.data.AppDatabase
import com.example.portfolio.data.ArticleApi
import com.example.portfolio.data.ArticleDao
import com.example.portfolio.data.ArticleRepositoryImpl
import com.example.portfolio.domain.ArticleRepository
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
class AppModule(private val context: Context) {

    @Provides
    @Singleton
    fun context(): Context = context.applicationContext

    @Provides
    @Singleton
    fun database(context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "articles.db").build()

    @Provides
    fun articleDao(database: AppDatabase): ArticleDao = database.articleDao()

    @Provides
    @Singleton
    fun api(): ArticleApi = Retrofit.Builder()
        .baseUrl("https://example.com/api/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()
        .create(ArticleApi::class.java)

    @Provides
    @Singleton
    fun repository(api: ArticleApi, dao: ArticleDao): ArticleRepository =
        ArticleRepositoryImpl(api, dao)
}
