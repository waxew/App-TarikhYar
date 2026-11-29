package ir.tarikhyar.app.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import ir.tarikhyar.app.core.database.dao.EventDao
import ir.tarikhyar.app.core.database.dao.PersonDao
import ir.tarikhyar.app.core.database.entity.EventEntity
import ir.tarikhyar.app.core.database.entity.PersonEntity

@Database(
    entities = [EventEntity::class, PersonEntity::class],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun eventDao(): EventDao
    abstract fun personDao(): PersonDao
}
