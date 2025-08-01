package gtr.adam.hwbase.data.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import gtr.adam.hwbase.data.dao.HWDao
import gtr.adam.hwbase.data.database.HWDatabase
import gtr.adam.hwbase.data.datasource.HWLocalRepositoryImpl
import gtr.adam.hwbase.data.datasource.HWRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideHWDao(dataBase: HWDatabase): HWDao {
        return dataBase.hwDao()
    }

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): HWDatabase {
        return HWDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideHWRepository(
        dao: HWDao
    ): HWRepository {
        return HWLocalRepositoryImpl(dao)
    }
}