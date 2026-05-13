package pe.edu.upc.easyevent.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import pe.edu.upc.easyevent.features.home.data.repository.EventRepositoryImpl
import pe.edu.upc.easyevent.features.home.domain.repository.EventRepository

@Module
@InstallIn(ViewModelComponent::class)
interface RepositoryModule {

    @Binds
    fun provideEventRepository(eventRepositoryImpl: EventRepositoryImpl): EventRepository
}