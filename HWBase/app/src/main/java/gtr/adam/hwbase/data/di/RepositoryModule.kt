package gtr.adam.hwbase.data.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import gtr.adam.hwbase.data.dao.HWCarDao
import gtr.adam.hwbase.data.dao.HWCarTagDao
import gtr.adam.hwbase.data.dao.HWTagDao
import gtr.adam.hwbase.data.database.HWDatabase
import gtr.adam.hwbase.data.datasource.HWLocalRepositoryImpl
import gtr.adam.hwbase.data.datasource.HWRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideHWDao(dataBase: HWDatabase): HWCarDao {
        return dataBase.hwDao()
    }

    @Provides
    @Singleton
    fun provideHWTagDao(dataBase: HWDatabase): HWTagDao {
        return dataBase.tagDao()
    }

    @Provides
    @Singleton
    fun provideHWCarTagDao(dataBase: HWDatabase): HWCarTagDao {
        return dataBase.carTagDao()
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
        carDao: HWCarDao,
        tagDao: HWTagDao,
        carTagDao: HWCarTagDao
    ): HWRepository {
        return HWLocalRepositoryImpl(carDao, tagDao, carTagDao)
    }
}