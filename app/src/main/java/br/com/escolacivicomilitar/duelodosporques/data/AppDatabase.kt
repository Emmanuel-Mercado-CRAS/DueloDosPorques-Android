package br.com.escolacivicomilitar.duelodosporques.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [MaterialEstudo::class, Partida::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun materialDao(): MaterialDao
    abstract fun partidaDao(): PartidaDao

    companion object {
        @Volatile
        private var INSTANCIA: AppDatabase? = null

        /** Singleton: o app inteiro usa uma única conexão com o arquivo duelo.db. */
        fun getInstance(context: Context): AppDatabase =
            INSTANCIA ?: synchronized(this) {
                INSTANCIA ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "duelo.db"
                ).build().also { INSTANCIA = it }
            }
    }
}
