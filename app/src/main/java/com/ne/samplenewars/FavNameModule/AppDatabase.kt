package com.ne.samplenewars.FavNameModule

import android.content.Context
import android.util.Log
import androidx.room.*
/*
  Ye class dono tables (SuffName aur FavName) aur unka DB handle karti hai.
  Dono entities ek hi jagah register ki gayi hain.
*/

@Entity(tableName = "suff_names")
data class SuffName(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String
)

@Entity(tableName = "fav_names")
data class FavName(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String
)

@Dao
interface AppDao {
    // Suff data operations
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSuffName(name: SuffName)
    @Query("SELECT * FROM suff_names")
    suspend fun getAllSuffNames(): List<SuffName>
    // Fav data operations
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavName(name: FavName)
    @Query("SELECT * FROM fav_names")
    suspend fun getAllFavNames(): List<FavName>
    @Query("DELETE FROM fav_names WHERE id = :id")
    suspend fun deleteFavById(id: Long)
}

@Database(entities = [SuffName::class, FavName::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                ).build()
                Log.d("DB_LOG", "Database instance created ✅")
                INSTANCE = instance
                instance
            }
        }
    }
}
