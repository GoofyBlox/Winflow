package com.winflow.app.service.notification

import android.content.Context
import com.winflow.app.room.DatabaseRepository
import com.winflow.app.room.NotificationAppsEntity
import kotlinx.coroutines.flow.Flow

/**
 * @author sunshine
 * @date 2022/1/6
 */
class NotificationViewModel(context: Context) {
    private val repository = DatabaseRepository(context)

    fun getAllNotificationApps(): Flow<List<NotificationAppsEntity>?> {
        return repository.getAllNotificationByFlow()
    }

}