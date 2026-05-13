package pe.edu.upc.easyevent.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import pe.edu.upc.easyevent.features.home.data.local.EventDao
import pe.edu.upc.easyevent.features.home.data.local.EventEntity

@Database(entities = [EventEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun eventDao(): EventDao
}