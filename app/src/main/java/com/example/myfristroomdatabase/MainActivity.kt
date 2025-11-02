package com.example.myfristroomdatabase

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myfristroomdatabase.database.NoteDatabase
import com.example.myfristroomdatabase.databinding.ActivityMainBinding
import com.example.myfristroomdatabase.entity.Note
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: NoteDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = NoteDatabase.getDatabase(this)

        binding.btnSave.setOnClickListener {
            val noteText = binding.editNote.text.toString()
            if (noteText.isNotEmpty()) {
                lifecycleScope.launch {
                    db.noteDao().insertNote(Note(text = noteText))
                    val notes = db.noteDao().getAllNotes()
                    binding.tvNotes.text = notes.joinToString("\n") { it.text }
                    binding.editNote.text.clear()
                }
            }
        }
    }
}
