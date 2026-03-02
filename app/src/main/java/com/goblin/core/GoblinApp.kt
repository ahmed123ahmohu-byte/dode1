package com.goblin.core

import android.app.Application
import com.goblin.data.repository.ChatRepository
import com.goblin.personality.PersonalityManager

class GoblinApp : Application() {
    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}

class AppContainer(application: Application) {
    val personalityManager = PersonalityManager(application)
    val chatRepository = ChatRepository(application, personalityManager)
}
