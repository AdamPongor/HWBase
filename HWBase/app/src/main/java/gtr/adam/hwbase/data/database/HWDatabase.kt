package gtr.adam.hwbase.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import gtr.adam.hwbase.data.dao.HWCarDao
import gtr.adam.hwbase.data.dao.HWCarTagDao
import gtr.adam.hwbase.data.dao.HWTagDao
import gtr.adam.hwbase.data.entity.HWCarTagCrossRef
import gtr.adam.hwbase.data.entity.HWEntity
import gtr.adam.hwbase.data.entity.HWTagEntity

@Database(entities = [
    HWEntity::class,
    HWTagEntity::class,
    HWCarTagCrossRef::class
                     ], version = 6)
abstract class HWDatabase(): RoomDatabase() {
    abstract fun hwDao(): HWCarDao
    abstract fun tagDao(): HWTagDao
    abstract fun carTagDao(): HWCarTagDao
    companion object {
        @Volatile
        private var INSTANCE: HWDatabase? = null

        fun getDatabase(context: Context): HWDatabase  {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, HWDatabase::class.java, "hw_database")
                    .addMigrations(MIGRATION_1_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6)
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

val MIGRATION_5_6 = object : Migration(5, 6) {
    override fun migrate(database: SupportSQLiteDatabase) {

        database.execSQL("""
            CREATE TABLE IF NOT EXISTS hw_tag (
                tagId INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                name TEXT NOT NULL
            )
        """)

        database.execSQL("""
            CREATE UNIQUE INDEX IF NOT EXISTS index_hw_tag_name
            ON hw_tag(name)
        """)

        database.execSQL("""
            CREATE TABLE IF NOT EXISTS hw_car_tag (
                carId INTEGER NOT NULL,
                tagId INTEGER NOT NULL,
                isCompleted INTEGER NOT NULL DEFAULT 0,
                PRIMARY KEY (carId, tagId),
                FOREIGN KEY(carId) REFERENCES hw_car(id) ON DELETE CASCADE,
                FOREIGN KEY(tagId) REFERENCES hw_tag(tagId) ON DELETE CASCADE
            )
        """)

        database.execSQL("""
            CREATE INDEX IF NOT EXISTS index_hw_car_tag_carId
            ON hw_car_tag(carId)
        """)

        database.execSQL("""
            CREATE INDEX IF NOT EXISTS index_hw_car_tag_tagId
            ON hw_car_tag(tagId)
        """)
    }
}