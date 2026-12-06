package com.example.newsapp.di.modules

import com.example.newsapp.MyApplication
import dagger.Module
import javax.inject.Singleton


@Module
@Singleton
class ApplicationModule(private val application: MyApplication) {


}