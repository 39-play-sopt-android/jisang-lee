package org.sopt.play.post.data

import javax.inject.Inject
import javax.inject.Singleton
import org.sopt.play.network.apiResult
import org.sopt.play.post.data.dto.CreatePostRequest
import org.sopt.play.post.data.dto.UpdatePostRequest
import org.sopt.play.post.model.Post

@Singleton
class PostRepository @Inject constructor(
    private val service: PostService
) {
    suspend fun getPosts(keyword: String): Result<List<Post>> = apiResult {
        service.getPosts(keyword = keyword).data.posts.map { post -> post.toPost() }
    }

    suspend fun createPost(
        authorizationCode: String,
        title: String,
        content: String,
        author: String
    ): Result<Unit> = apiResult {
        service.createPost(
            authorizationCode = authorizationCode,
            request = CreatePostRequest(
                title = title,
                content = content,
                author = author
            )
        )
    }

    suspend fun updatePost(
        authorizationCode: String,
        postId: Long,
        title: String,
        content: String
    ): Result<Unit> = apiResult {
        service.updatePost(
            authorizationCode = authorizationCode,
            postId = postId,
            request = UpdatePostRequest(
                title = title,
                content = content
            )
        )
    }

    suspend fun deletePost(
        authorizationCode: String,
        postId: Long
    ): Result<Unit> = apiResult {
        service.deletePost(
            authorizationCode = authorizationCode,
            postId = postId
        )
    }
}
