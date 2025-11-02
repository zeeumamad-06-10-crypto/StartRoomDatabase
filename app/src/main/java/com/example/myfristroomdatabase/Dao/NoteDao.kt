package com.example.myfristroomdatabase.Dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.myfristroomdatabase.entity.Note

@Dao
interface NoteDao {

 @Insert
 suspend fun insertNote(note: Note)

 @Query("SELECT * FROM notes")
 suspend fun getAllNotes(): List<Note>
}
