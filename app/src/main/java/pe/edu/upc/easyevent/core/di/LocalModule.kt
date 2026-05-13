package pe.edu.upc.easyevent.core.di

import android.app.Application
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import pe.edu.upc.easyevent.core.database.AppDatabase


@Module
@InstallIn(SingletonComponent::class)
object LocalModule {

    @Provides
    @Singleton
    fun providesAppDatabase(application: Application): AppDatabase = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "easyevent.db"
    ).build()


    @Provides
    @Singleton
    fun providesEventDao(appDatabase: AppDatabase) = appDatabase.eventDao()
}