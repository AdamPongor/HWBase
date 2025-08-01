package gtr.adam.hwbase.domain.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import gtr.adam.hwbase.data.datasource.HWRepository
import gtr.adam.hwbase.domain.usecases.DeleteCarUseCase
import gtr.adam.hwbase.domain.usecases.GetSearchHelpersUseCase
import gtr.adam.hwbase.domain.usecases.HWUseCases
import gtr.adam.hwbase.domain.usecases.LoadCarUseCase
import gtr.adam.hwbase.domain.usecases.LoadListUseCase
import gtr.adam.hwbase.domain.usecases.SaveCarUseCase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HWUseCaseModule {

    @Singleton
    @Provides
    fun provideHWUseCases(
        repository: HWRepository,
        loadListUseCase: LoadListUseCase,
        saveCarUseCase: SaveCarUseCase,
        loadCarUseCase: LoadCarUseCase,
        deleteCarUseCase: DeleteCarUseCase,
        searchHelpersUseCase: GetSearchHelpersUseCase
    ): HWUseCases = HWUseCases(
        repository = repository,
        loadListUseCase = loadListUseCase,
        saveCarUseCase = saveCarUseCase,
        loadCarUseCase = loadCarUseCase,
        deleteCarUseCase = deleteCarUseCase,
        searchHelpersUseCase = searchHelpersUseCase
    )

    @Singleton
    @Provides
    fun provideLoadListUseCase(
        repository: HWRepository
    ): LoadListUseCase = LoadListUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideSaveCarUseCase(
        repository: HWRepository,
        context: Context
    ): SaveCarUseCase = SaveCarUseCase(
        context = context,
        repository = repository
    )

    @Singleton
    @Provides
    fun provideLoadCarUseCase(
        repository: HWRepository
    ): LoadCarUseCase = LoadCarUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideDeleteCarUseCase(
        repository: HWRepository
    ): DeleteCarUseCase = DeleteCarUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideSearchHelperUseCase(
        repository: HWRepository
    ): GetSearchHelpersUseCase = GetSearchHelpersUseCase(
        repository = repository
    )
}