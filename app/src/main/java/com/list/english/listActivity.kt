package com.list.english

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.io.BufferedReader
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStreamReader

class listActivity : AppCompatActivity(), name.DialogListener {

    private lateinit var adapter: ArrayAdapter<String>
    private val wordList: MutableList<String> = mutableListOf()
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.wordnote_list)

        val listView = findViewById<ListView>(R.id.listView)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, wordList)
        listView.adapter = adapter

        sharedPreferences = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

        val filename = "wordlist_list.txt"

        try {
            createEmptyFile(filename)
            val inputStream = openFileInput(filename)
            val buffer = ByteArray(inputStream.available())
            inputStream.read(buffer)
            inputStream.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }

        val file = File(filesDir, filename)
        val inputStream = FileInputStream(file)
        val bufferedReader = BufferedReader(InputStreamReader(inputStream))
        var line: String? = bufferedReader.readLine()
        while (line != null) {
            wordList.add(line)
            line = bufferedReader.readLine()
        }
        inputStream.close()

        val fab = findViewById<FloatingActionButton>(R.id.fabadd)
        fab.setOnClickListener {
            showAddWordDialog()
        }

        val back = findViewById<Button>(R.id.back)
        back.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        listView.setOnItemClickListener { adapterView, view, position, id ->
            val clickedRoom = wordList[position]
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("clickedRoom", clickedRoom)
            startActivity(intent)
        }
    }

    private fun showAddWordDialog() {
        val dialog = name(this)
        dialog.listener = this
        dialog.show()
    }

    override fun onAddWord(word: String) {
        wordList.add(word)
        adapter.notifyDataSetChanged()
        val filename = "wordlist_list.txt"
        val outputStream = openFileOutput(filename, Context.MODE_APPEND)
        outputStream.write("$word\n".toByteArray())
        createEmptyFile("$word.txt")
        outputStream.close()
    }

    private fun createEmptyFile(filename: String) {
        val file = File(filesDir, filename)
        if (!file.exists()) {
            try {
                file.createNewFile()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }

    private fun fileExists(filename: String): Boolean {
        val file = File(filesDir, filename)
        return file.exists()
    }

    private fun writeToFile(filename: String, content: String) {
        val file = File(filesDir, filename)
        val outputStream = FileOutputStream(file)
        outputStream.write(content.toByteArray())
        outputStream.close()
    }
}
