package gtr.adam.hwbase.domain.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import gtr.adam.hwbase.data.datasource.HWRepository
import gtr.adam.hwbase.domain.usecases.AddTagToCarUseCase
import gtr.adam.hwbase.domain.usecases.CreateTagUseCase
import gtr.adam.hwbase.domain.usecases.DeleteCarUseCase
import gtr.adam.hwbase.domain.usecases.GetSearchHelpersUseCase
import gtr.adam.hwbase.domain.usecases.HWUseCases
import gtr.adam.hwbase.domain.usecases.LoadAllTagsUseCase
import gtr.adam.hwbase.domain.usecases.LoadCarUseCase
import gtr.adam.hwbase.domain.usecases.LoadListUseCase
import gtr.adam.hwbase.domain.usecases.LoadTagsForCarUseCase
import gtr.adam.hwbase.domain.usecases.SaveCarUseCase
import gtr.adam.hwbase.domain.usecases.SetTagCompletedUseCase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HWUseCaseModule {

    @Singleton
    @Provides
    fun provideHWUseCases(
        loadListUseCase: LoadListUseCase,
        saveCarUseCase: SaveCarUseCase,
        loadCarUseCase: LoadCarUseCase,
        deleteCarUseCase: DeleteCarUseCase,
        searchHelpersUseCase: GetSearchHelpersUseCase,
        loadAllTagsUseCase: LoadAllTagsUseCase,
        createTagUseCase: CreateTagUseCase,
        loadTagsForCarUseCase: LoadTagsForCarUseCase,
        addTagToCarUseCase: AddTagToCarUseCase,
        setTagCompletedUseCase: SetTagCompletedUseCase
    ): HWUseCases = HWUseCases(
        loadList = loadListUseCase,
        saveCar = saveCarUseCase,
        loadCar = loadCarUseCase,
        deleteCar = deleteCarUseCase,
        searchHelpers = searchHelpersUseCase,
        loadAllTags = loadAllTagsUseCase,
        createTag = createTagUseCase,
        loadTagsForCar = loadTagsForCarUseCase,
        addTagToCar = addTagToCarUseCase,
        setTagCompleted = setTagCompletedUseCase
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

    @Singleton
    @Provides
    fun provideLoadAllTagsUseCase(
        repository: HWRepository
    ): LoadAllTagsUseCase = LoadAllTagsUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideCreateTagUseCase(
        repository: HWRepository
    ): CreateTagUseCase = CreateTagUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideLoadTagsForCarUseCase(
        repository: HWRepository
    ): LoadTagsForCarUseCase = LoadTagsForCarUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideAddTagToCarUseCase(
        repository: HWRepository
    ): AddTagToCarUseCase = AddTagToCarUseCase(
        repository = repository
    )

    @Singleton
    @Provides
    fun provideSetTagCompletedUseCase(
        repository: HWRepository
    ): SetTagCompletedUseCase = SetTagCompletedUseCase(
        repository = repository
    )
}