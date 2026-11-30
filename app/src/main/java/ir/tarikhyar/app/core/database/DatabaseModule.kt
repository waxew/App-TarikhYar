package ir.tarikhyar.app.core.database

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import ir.tarikhyar.app.core.database.migration.Migration_1_2

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "tarikhyar_database"
        )
            .addMigrations(Migration_1_2.INSTANCE)
            .build()
    }

    @Provides
    fun provideEventDao(database: AppDatabase) = database.eventDao()

    @Provides
    fun providePersonDao(database: AppDatabase) = database.personDao()
}
