package com.example.portfolio.domain

data class Article(val id: String, val title: String, val summary: String, val bookmarked: Boolean = false)

interface ArticleRepository {
    fun observeArticles(): kotlinx.coroutines.flow.Flow<List<Article>>
    suspend fun refresh(): Result<Unit>
    suspend fun setBookmarked(id: String, bookmarked: Boolean)
}

class ObserveArticlesUseCase(private val repository: ArticleRepository) {
    operator fun invoke() = repository.observeArticles()
}
