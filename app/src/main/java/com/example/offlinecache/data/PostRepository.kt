package com.example.offlinecache.data

import com.example.offlinecache.data.local.PostDao
import com.example.offlinecache.data.local.PostEntity
import com.example.offlinecache.data.remote.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PostRepository(
    private val api: ApiService,
    private val dao: PostDao
) {
    data class LoadResult(val posts: List<PostEntity>, val fromCache: Boolean)

    suspend fun loadPosts(): LoadResult = withContext(Dispatchers.IO) {
        try {
            val remote = api.getPosts()
            val now = System.currentTimeMillis()
            val entities = remote.map { PostEntity(it.id, it.title, it.body, now) }

            dao.clearAll()
            dao.insertAll(entities)

            LoadResult(posts = entities, fromCache = false)
        } catch (e: Exception) {
            val cached = dao.getAll()
            if (cached.isNotEmpty()) {
                LoadResult(posts = cached, fromCache = true)
            } else {
                throw e
            }
        }
    }
}
