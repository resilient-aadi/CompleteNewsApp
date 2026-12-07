package com.example.newsapp.di.component


import android.content.Context
import com.example.newsapp.MyApplication
import com.example.newsapp.di.ApplicationContext
import com.example.newsapp.di.modules.ApplicationModule
import dagger.Component
import me.amitshekhar.newsapp.data.api.NetworkService
import me.amitshekhar.newsapp.data.repository.TopHeadlineRepository
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun inject(application: MyApplication)

    @ApplicationContext
    fun getContext(): Context

    fun getNetworkService(): NetworkService

    fun getTopHeadlineRepository(): TopHeadlineRepository

}