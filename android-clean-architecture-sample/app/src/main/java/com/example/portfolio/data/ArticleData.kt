package com.example.portfolio.data

import androidx.room.*
import com.example.portfolio.domain.Article
import com.example.portfolio.domain.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.http.GET
import javax.inject.Inject

@Entity(tableName = "articles")
data class ArticleEntity(@PrimaryKey val id: String, val title: String, val summary: String, val bookmarked: Boolean)

data class ArticleDto(val id: String, val title: String, val summary: String)

@Database(entities = [ArticleEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
}

interface ArticleApi { @GET("articles") suspend fun articles(): List<ArticleDto> }

@Dao
interface ArticleDao {
    @Query("SELECT * FROM articles ORDER BY title") fun observe(): Flow<List<ArticleEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertAll(items: List<ArticleEntity>)
    @Query("UPDATE articles SET bookmarked = :value WHERE id = :id") suspend fun setBookmarked(id: String, value: Boolean)
}

class ArticleRepositoryImpl @Inject constructor(
    private val api: ArticleApi,
    private val dao: ArticleDao,
) : ArticleRepository {
    override fun observeArticles(): Flow<List<Article>> = dao.observe().map { rows ->
        rows.map { Article(it.id, it.title, it.summary, it.bookmarked) }
    }

    override suspend fun refresh(): Result<Unit> = runCatching {
        dao.upsertAll(api.articles().map { ArticleEntity(it.id, it.title, it.summary, false) })
    }

    override suspend fun setBookmarked(id: String, bookmarked: Boolean) = dao.setBookmarked(id, bookmarked)
}
