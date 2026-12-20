package org.sopt.play.network

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.sopt.play.auth.data.AuthService
import org.sopt.play.post.data.PostService

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    fun provideAuthService(): AuthService = ApiFactory.authService

    @Provides
    fun providePostService(): PostService = ApiFactory.postService
}
