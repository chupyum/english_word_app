package com.list.english
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentManager
import java.io.BufferedReader
import java.io.File
import java.io.FileInputStream
import java.nio.file.Files
import java.nio.file.Paths
import java.io.FileOutputStream
import com.list.english.databinding.TestBinding
import java.io.InputStreamReader
import java.util.Random
class test:AppCompatActivity() {
    private lateinit var binding: TestBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = TestBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var randomIndex = Random().nextInt(4)
        val meanings = listOf(
            binding.meaning0,
            binding.meaning1,
            binding.meaning2,
            binding.meaning3
        )
        val select = meanings[randomIndex]
        val deselect = meanings.filterIndexed { index, _ -> index != randomIndex }
    if(intent.hasExtra("clickedRoom"))
    {
        val clickedRoom = intent.getStringExtra("clickedRoom")
        val filePath = "$clickedRoom.txt"
        binding.textView5.text = clickedRoom
        val file = File(filesDir, filePath)
        val lineCount = file.readLines().size
        Log.d("lineCount",lineCount.toString())

        select.text = "dkssus"

    }
        binding.back11.setOnClickListener {
            val receivedIntent = intent // Get the intent that started this activity
            val clickedRoom = receivedIntent?.getStringExtra("clickedRoom") // Safely get the extra

            val newIntent = Intent(this, MainActivity::class.java)
            newIntent.putExtra("clickedRoom", clickedRoom) // Pass to the new intent

            startActivity(newIntent)
        }

        select.setOnClickListener {
        select.backgroundTintList = getColorStateList(R.color.green)

        }
        deselect.forEach { meaningView ->
            meaningView.setOnClickListener {
                meaningView.backgroundTintList = getColorStateList(R.color.red) // 배경 색상 변경
            }
        }










    }
}