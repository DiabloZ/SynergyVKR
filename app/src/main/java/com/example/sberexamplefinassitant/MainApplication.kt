package com.example.sberexamplefinassitant

import android.app.Application
import com.example.sberexamplefinassitant.di.AppComponent
import com.example.sberexamplefinassitant.di.DaggerAppComponent

class MainApplication : Application() {

    lateinit var appComponent: AppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.create()
    }
}
