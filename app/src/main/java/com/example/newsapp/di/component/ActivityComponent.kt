package com.example.newsapp.di.component

import com.example.newsapp.di.ActivityScope
import com.example.newsapp.di.modules.ActivityModule
import com.example.newsapp.presentation.ui.NewsAppMainActivity
import dagger.Component

@ActivityScope
@Component(dependencies = [ApplicationComponent::class], modules = [ActivityModule::class])
interface ActivityComponent {

    fun inject(activity: NewsAppMainActivity    )

}