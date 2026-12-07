package com.example.clinicamerakiapp.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Update
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow
import androidx.room.OnConflictStrategy

@Entity(tableName = "atendimentos")
data class AtendimentoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val horario: String,
    val paciente: String,
    val especialidade: String,
    val status: String,
    val evolucao: String
)

@Dao
interface AtendimentoDao {

    @Query("SELECT * FROM atendimentos ORDER BY id ASC")
    fun listarTodos(): Flow<List<AtendimentoEntity>>

    @Query("SELECT COUNT(*) FROM atendimentos")
    suspend fun contarAtendimentos(): Int

    @Insert
    suspend fun inserir(atendimento: AtendimentoEntity)

    @Delete
    suspend fun apagar(atendimento: AtendimentoEntity)

    @Update
    suspend fun atualizar(atendimento: AtendimentoEntity)
}

@Database(
    entities = [AtendimentoEntity::class],
    version = 1
)

// herenaça
abstract class BancoDeDados : RoomDatabase() {
    abstract fun atendimentoDao(): AtendimentoDao

    companion object {

        @Volatile
        private var INSTANCE: BancoDeDados? = null

        fun getDatabase(context: Context): BancoDeDados {

            return INSTANCE ?: synchronized(this) {

                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    BancoDeDados::class.java,
                    "clinica_meraki_database"
                ).build()

                INSTANCE = instancia

                instancia
            }
        }
    }
}