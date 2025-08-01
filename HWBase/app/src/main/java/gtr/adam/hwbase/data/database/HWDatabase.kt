package gtr.adam.hwbase.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import gtr.adam.hwbase.data.dao.HWDao
import gtr.adam.hwbase.data.entity.HWEntity

@Database(entities = [HWEntity::class], version = 5)
abstract class HWDatabase(): RoomDatabase() {
    abstract fun hwDao(): HWDao

    companion object {
        @Volatile
        private var INSTANCE: HWDatabase? = null

        fun getDatabase(context: Context): HWDatabase  {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, HWDatabase::class.java, "hw_database")
                    .addMigrations(MIGRATION_1_3, MIGRATION_3_4, MIGRATION_4_5)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

val MIGRATION_1_3 = object : Migration(1, 3) {
    override fun migrate(database: SupportSQLiteDatabase) {
        // Add the new column with a default value
        database.execSQL("ALTER TABLE hw_car ADD COLUMN edition TEXT NOT NULL DEFAULT ''")
    }
}

val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("CREATE INDEX index_hw_car_brand ON hw_car(brand)")
        database.execSQL("CREATE INDEX index_hw_car_model ON hw_car(model)")
    }
}

val MIGRATION_4_5 = object : Migration(4, 5) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE hw_car ADD COLUMN imagepath TEXT")
    }
}