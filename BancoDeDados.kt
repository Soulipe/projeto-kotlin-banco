package com.example.bibliotecalocal

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nome: String,
    val email: String
)

@Entity(tableName = "livros")
data class Livro(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titulo: String,
    val autor: String
)

@Entity(
    tableName = "emprestimos",
    foreignKeys = [
        ForeignKey(entity = Usuario::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = Livro::class, parentColumns = ["id"], childColumns = ["livroId"], onDelete = ForeignKey.CASCADE)
    ]
)
data class Emprestimo(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val usuarioId: Long,
    val livroId: Long,
    val dataEmprestimo: String
)

@Dao
interface BibliotecaDao {
    @Insert suspend fun inserirUsuario(usuario: Usuario)
    @Query("SELECT * FROM usuarios") fun listarUsuarios(): Flow<List<Usuario>>

    @Insert suspend fun inserirLivro(livro: Livro)
    @Query("SELECT * FROM livros") fun listarLivros(): Flow<List<Livro>>

    @Insert suspend fun registrarEmprestimo(emprestimo: Emprestimo)
}

@Database(entities = [Usuario::class, Livro::class, Emprestimo::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bibliotecaDao(): BibliotecaDao
}
