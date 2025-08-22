package com.list.english

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentManager
import com.list.english.databinding.ActivityMainBinding
import java.io.BufferedReader
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStreamReader

class MainActivity : AppCompatActivity(), WordDialog.DialogListener, CameraDialogFragment.DialogListener,user_adapter.OnButtonClickListener,fixActivity.DialogListener {

    // View Binding 인스턴스 선언
    private lateinit var binding: ActivityMainBinding



    override fun onAddWord(word: String, meaning: String, check: Boolean) {
        Log.d("CameraActivity", "왔음")
        if (intent.hasExtra("clickedRoom")) {
            val clickedRoom = intent.getStringExtra("clickedRoom")
            val filename = "$clickedRoom.txt"
            val newWord = user(word, meaning, check) // User 객체 생성

            try {
                val outputStream = openFileOutput(filename, Context.MODE_APPEND)
                val newContent = "$word,$meaning,$check\n"
                outputStream.write(newContent.toByteArray())
                outputStream.close()
                wordList.add(newWord) // 리스트에 단어 추가
                adapter.notifyDataSetChanged() // 어댑터 갱신
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "오류발생", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private lateinit var adapter: user_adapter
    private val wordList = arrayListOf<user>(
        user("word", "단어", false)
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        wordList.clear()

        // View Binding 초기화
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.fabclose.hide()
        binding.fabpencil.hide()
        binding.fabpicture.hide()
        binding.test.hide()

        if (intent.hasExtra("clickedRoom")) {
            val clickedRoom = intent.getStringExtra("clickedRoom")
            val filename = "$clickedRoom.txt"
            binding.textView.text = clickedRoom
            val file = File(filesDir, filename)
            if (!file.exists()) {
                file.createNewFile()
            }

            val inputStream = FileInputStream(file)
            val bufferedReader = BufferedReader(InputStreamReader(inputStream))
            var line: String? = bufferedReader.readLine()

            while (line != null) {
                if (line != "" && line != "true" && line != "false") {
                    val parts = line.split(",")
                    val word = parts[0]
                    val meaning = parts[1]
                    val check = parts[2].toBoolean()
                    val newWord = user(word, meaning,check)
                    wordList.add(newWord)
                    line = bufferedReader.readLine()
                } else {
                    line = bufferedReader.readLine()
                }
            }
            inputStream.close()
        }

        adapter = user_adapter(this, wordList, this)
        binding.listView.adapter = adapter

        binding.fabpencil.setOnClickListener {
            val wordDialog = WordDialog(this)
            wordDialog.setDialogListener(this)
            wordDialog.show()
        }

        binding.back.setOnClickListener {
            val intent = Intent(this, listActivity::class.java)
            startActivity(intent)
        }
        binding.listView.setOnItemClickListener { adapterView, view, position, id ->
            val clickedRoom = wordList[position]
            Log.d("MainActivity", "clickedRoom: $clickedRoom")
        }
        binding.fabpicture.setOnClickListener {
            val fragmentManager: FragmentManager = supportFragmentManager
            val newFragment = CameraDialogFragment(this)
            newFragment.setDialogListener(this)
            newFragment.show(fragmentManager, "camera_dialog")
        }

        binding.fabclose.setOnClickListener {
            binding.fabclose.hide()
            binding.fabpencil.hide()
            binding.fabpicture.hide()
            binding.fabadd.show()
            binding.test.hide()
        }
        binding.test.setOnClickListener {
            val receivedIntent = intent // Get the intent that started this activity
            val clickedRoom = receivedIntent?.getStringExtra("clickedRoom") // Safely get the extra

            val newIntent = Intent(this, test::class.java)
            newIntent.putExtra("clickedRoom", clickedRoom) // Pass to the new intent
            startActivity(newIntent)
        }

        binding.fabadd.setOnClickListener {
            binding.fabclose.show()
            binding.fabpencil.show()
            binding.fabpicture.show()
            binding.test.show()
            binding.fabadd.hide()
        }
    }

    override fun onButtonClick(
        name: String,
        mean: String,
        button: Int,
        newname: String,
        newmean: String,
    ) {

        if (intent.hasExtra("clickedRoom")) {
            val clickedRoom = intent.getStringExtra("clickedRoom")
            val filename = "$clickedRoom.txt"
            val file = File(filesDir, filename)
            val inputStream = FileInputStream(file)
            val fileInputStream = FileInputStream(file)
            val content = fileInputStream.bufferedReader().use { it.readText() }
            fileInputStream.close()
            var oldString = "$name,$mean"
            if (button == 6) {
                if (newname == "   ") {
                    val fragmentManager: FragmentManager = supportFragmentManager
                    val newFragment = fixActivity()
                    newFragment.setDialogListener(this)
                    newFragment.show(fragmentManager, "$name+$mean")

                }


                val newname = newname
                val meaning = newmean
                val newString = "$newname,$meaning"
                val modifiedContent = content.replace(oldString, newString)
                val fileOutputStream = FileOutputStream(file)
                fileOutputStream.write(modifiedContent.toByteArray())
                fileOutputStream.close()
            }
            if (button == 9) {
                val newString = ""
                oldString = "$name,$mean,"
                val modifiedContent = content.replace(oldString, newString)
                val fileOutputStream = FileOutputStream(file)
                fileOutputStream.write(modifiedContent.toByteArray())
                fileOutputStream.close()

            }
            wordList.clear()
            val bufferedReader = BufferedReader(InputStreamReader(inputStream))
            var line: String? = bufferedReader.readLine()
            while (line != null) {
                if (line != "" && line != "true" && line != "false") {
                    val parts = line.split(",")
                    val word = parts[0]
                    val meaning = parts[1]
                    val check = parts[2].toBoolean()
                    val newWord = user(word, meaning,check)
                    wordList.add(newWord)
                    Log.d("MainActivity", "$word $meaning")
                    line = bufferedReader.readLine()
                } else {
                    line = bufferedReader.readLine()
                }
            }
            inputStream.close()
            adapter.notifyDataSetChanged()
        }

    }

    override fun checkboxclick(name: String, mean: String, check: Boolean) {
        if (intent.hasExtra("clickedRoom")) {
            val clickedRoom = intent.getStringExtra("clickedRoom")
            val filename = "$clickedRoom.txt"
            val file = File(filesDir, filename)
            val inputStream = FileInputStream(file)
            val fileInputStream = FileInputStream(file)
            val content = fileInputStream.bufferedReader().use { it.readText() }
            fileInputStream.close()
            if(check ==true )
            {
                val oldString = "$name,$mean,false"
                val newString = "$name,$mean,$check"
                val modifiedContent = content.replace(oldString, newString)
                val fileOutputStream = FileOutputStream(file)
                fileOutputStream.write(modifiedContent.toByteArray())
                fileOutputStream.close()
            }
            else
            {
                val oldString = "$name,$mean,true"
                val newString = "$name,$mean,$check"
                val modifiedContent = content.replace(oldString, newString)
                val fileOutputStream = FileOutputStream(file)
                fileOutputStream.write(modifiedContent.toByteArray())
                fileOutputStream.close()
            }


        }

    }
}
