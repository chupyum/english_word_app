package com.list.english

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import com.google.android.material.floatingactionbutton.FloatingActionButton

class WordDialog(private val context: Context) {

    interface DialogListener {
        fun onAddWord(word: String, meaning: String,check: Boolean)
    }

    private var listener: DialogListener? = null

    fun setDialogListener(listener: DialogListener) {
        this.listener = listener
    }

    fun show() {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.diallog, null)
        val editTextWord = dialogView.findViewById<EditText>(R.id.editTextWord)
        val editTextMeaning = dialogView.findViewById<EditText>(R.id.editTextMeaning)
        val closeButton = dialogView.findViewById<FloatingActionButton>(R.id.floatingActionButton3)
        val addButton = dialogView.findViewById<Button>(R.id.button3)
        val dialog = AlertDialog.Builder(context).setView(dialogView).create()

        closeButton.setOnClickListener {
            dialog.dismiss()
        }

        addButton.setOnClickListener {
            val word = editTextWord.text.toString()
            val meaning = editTextMeaning.text.toString()
            if (word.isNotEmpty() && meaning.isNotEmpty()) {

                listener?.onAddWord(word, meaning,false)
                dialog.dismiss()
            }
        }
        dialog.show()
    }
}
