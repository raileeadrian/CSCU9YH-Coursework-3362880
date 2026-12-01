package com.example.assignment_3362880

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

class Page2Fragment : Fragment() {
    lateinit var viewModel: MyViewModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        viewModel = activity?.run { ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")
        val v = inflater.inflate(R.layout.page2_fragment, container, false)
        val dateText = v.findViewById<TextView>(R.id.dateText)
        val noteEdit = v.findViewById<EditText>(R.id.noteEdit)
        val clearButton = v.findViewById<Button>(R.id.clearButton)
        val saveButton = v.findViewById<Button>(R.id.saveButton)

        viewModel.selectedDate.observe(viewLifecycleOwner, Observer { date ->
            dateText.text = date
        })

        clearButton.setOnClickListener {
            noteEdit.text.clear()
        }

        saveButton.setOnClickListener {
            val text = noteEdit.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(requireContext(), "Please write a note first", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.addNote(text)
                Toast.makeText(requireContext(), "Note saved", Toast.LENGTH_SHORT).show()
                noteEdit.text.clear()
            }
        }
        return v
    }
}
