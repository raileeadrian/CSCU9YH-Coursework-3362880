package com.example.assignment_3362880

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
class MyViewModel : ViewModel() {

    private val _selectedDate = MutableLiveData<String>()
    val selectedDate: LiveData<String> get() = _selectedDate

    private val _notes = MutableLiveData<List<Note>>(emptyList())
    val notes: LiveData<List<Note>> get() = _notes

    init {
        _selectedDate.value = SimpleDateFormat("d/M/yyyy", Locale.getDefault()).format(Date())
    }

    fun setDate(d: String) {
        _selectedDate.value = d
    }

    fun addNote(text: String) {
        val date = _selectedDate.value ?: return
        _notes.value = (_notes.value ?: emptyList()) + Note(date, text)
    }
}