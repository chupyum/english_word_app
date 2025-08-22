package com.list.english

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import com.google.android.material.floatingactionbutton.FloatingActionButton


class name(private val context: Context) {
    interface DialogListener {
        fun onAddWord(word: String)
    }


    internal var listener: DialogListener? = null

    fun setDialogListener(listener: DialogListener) {
        this.listener = listener
    }

    fun show() {
        // 레이아웃 인플레이트
        val addwindow = LayoutInflater.from(context).inflate(R.layout.addwindow, null)
        val editTextWord = addwindow.findViewById<EditText>(R.id.editTextWord1)
        val closeButton = addwindow.findViewById<FloatingActionButton>(R.id.floatingActionButton31)
        val addButton = addwindow.findViewById<Button>(R.id.button31)

        // AlertDialog 생성
        val dialog = AlertDialog.Builder(context).setView(addwindow).create()

        // 닫기 버튼 클릭 리스너
        closeButton.setOnClickListener {
            dialog.dismiss() // 다이얼로그 닫기
        }

        // 추가 버튼 클릭 리스너
        addButton.setOnClickListener {
            val word = editTextWord.text.toString()
            if (word.isNotEmpty()) {
                listener?.onAddWord(word)
                dialog.dismiss()
            }
        }
        dialog.show()
    }


}
