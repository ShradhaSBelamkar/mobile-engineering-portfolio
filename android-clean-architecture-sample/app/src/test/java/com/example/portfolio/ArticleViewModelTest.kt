package com.example.portfolio

import com.example.portfolio.domain.Article
import com.example.portfolio.domain.ArticleRepository
import com.example.portfolio.ui.ArticleViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.*
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ArticleViewModelTest {
    @Test fun `exposes cached articles`() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val repo = object : ArticleRepository {
            override fun observeArticles() = MutableStateFlow(listOf(Article("1", "Clean Architecture", "Boundaries matter")))
            override suspend fun refresh() = Result.success(Unit)
            override suspend fun setBookmarked(id: String, bookmarked: Boolean) = Unit
        }
        val viewModel = ArticleViewModel(repo)
        advanceUntilIdle()
        assertEquals("Clean Architecture", viewModel.state.value.articles.single().title)
        Dispatchers.resetMain()
    }
}
