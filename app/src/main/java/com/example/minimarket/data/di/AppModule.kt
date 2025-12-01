package com.example.minimarket.data.di

import android.content.Context
import androidx.room.Room
import com.example.minimarket.data.local.ProductDao
import com.example.minimarket.data.local.ProductDatabase
import com.example.minimarket.data.remote.KtorClient
import com.example.minimarket.data.remote.ProductApiService
import com.example.minimarket.data.remote.ProductApiServiceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ProductDatabase =
        Room.databaseBuilder(context, ProductDatabase::class.java, "products_db").build()

    @Provides
    fun provideProductDao(db: ProductDatabase):ProductDao = db.productDao()

    @Provides
    @Singleton
    fun provideKtorClient(): HttpClient = KtorClient.client

    @Provides
    @Singleton
    fun provideApiService(client: HttpClient): ProductApiService =
        ProductApiServiceImpl(client)
}