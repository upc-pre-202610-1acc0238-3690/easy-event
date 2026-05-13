package pe.edu.upc.easyevent.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Named
import jakarta.inject.Singleton
import pe.edu.upc.easyevent.features.home.data.remote.EventService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object RemoteModule {

    @Provides
    @Named("baseUrl")
    fun providesBaseUrl() = "https://eventapp-c6dgh0gybvegb3f4.eastus-01.azurewebsites.net/api/"

    @Provides
    @Singleton
    fun providesRetrofit(@Named("baseUrl") baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun providesEventService(retrofit: Retrofit): EventService =
        retrofit.create(EventService::class.java)
}