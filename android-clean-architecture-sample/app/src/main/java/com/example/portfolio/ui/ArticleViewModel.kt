package com.example.portfolio.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.portfolio.domain.Article
import com.example.portfolio.domain.ArticleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ArticleUiState(val loading: Boolean = true, val articles: List<Article> = emptyList(), val error: String? = null)

@HiltViewModel
class ArticleViewModel @Inject constructor(private val repository: ArticleRepository) : ViewModel() {
    private val error = MutableStateFlow<String?>(null)
    val state: StateFlow<ArticleUiState> = combine(repository.observeArticles(), error) { articles, message ->
        ArticleUiState(loading = false, articles = articles, error = message)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ArticleUiState())

    init { refresh() }
    fun refresh() = viewModelScope.launch {
        repository.refresh().onFailure { error.value = "Could not refresh. Showing saved articles." }
    }
    fun toggleBookmark(article: Article) = viewModelScope.launch {
        repository.setBookmarked(article.id, !article.bookmarked)
    }
}
