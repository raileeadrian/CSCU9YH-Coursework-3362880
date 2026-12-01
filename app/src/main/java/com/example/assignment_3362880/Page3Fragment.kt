package com.example.assignment_3362880

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

class Page3Fragment : Fragment() {
    lateinit var viewModel: MyViewModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        viewModel = activity?.run { ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")
        val v = inflater.inflate(R.layout.page3_fragment, container, false)
        val listView = v.findViewById<ListView>(R.id.notesList)

        val adapter = ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1)
        listView.adapter = adapter

        viewModel.notes.observe(viewLifecycleOwner, Observer { notes ->
            adapter.clear()
            adapter.addAll(notes.map { note ->
                note.date + " - " + note.content.lines().first()
            })
            adapter.notifyDataSetChanged()
        })
        listView.setOnItemClickListener { _, _, position, _ ->
            val note = viewModel.notes.value?.getOrNull(position) ?: return@setOnItemClickListener
            AlertDialog.Builder(requireContext())
                .setTitle(note.date)
                .setMessage(note.content)
                .setPositiveButton("OK", null)
                .show()
        }
        return v
    }
}