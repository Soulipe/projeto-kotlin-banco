package com.example.bibliotecalocal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa o banco de dados local relacionado
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "biblioteca-banco"
        ).build()

        // Insere dados de teste para rodar localmente no dispositivo
        CoroutineScope(Dispatchers.IO).launch {
            db.bibliotecaDao().inserirUsuario(Usuario(nome = "Estudante Solitário", email = "aluno@escola.com"))
        }
    }
}
