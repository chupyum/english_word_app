package com.list.english

import android.Manifest
import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.widget.EditText
import android.graphics.Color
import android.widget.ImageView
import android.widget.TextView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.graphics.Bitmap
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.DialogFragment
import com.list.english.databinding.CamaraBinding
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

class CameraDialogFragment(private val context: Context) : DialogFragment() {

    interface DialogListener {
        fun onAddWord(word: String, meaning: String, check: Boolean)
    }

    private var listener: DialogListener? = null
    private var _binding: CamaraBinding? = null
    private val binding get() = _binding!!

    fun setDialogListener(listener: DialogListener) {
        this.listener = listener
    }

    private val REQUEST_IMAGE_CAPTURE = 1
    private val REQUEST_CAMERA_PERMISSION = 2
    private lateinit var photoFile: File
    private lateinit var imageView: ImageView
    private lateinit var visionTex: TextView
    var korean: Boolean = false
    var count = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = CamaraBinding.inflate(inflater, container, false)
        val view = binding.root
        requestCameraPermission()


        binding.cameraButton.setOnClickListener {
            openCamera()
        }
        binding.cameraButtonK.setOnClickListener {
            openCamera()
            korean = true
        }

        binding.pictureButtonK.setOnClickListener {
            opengallery()
            korean = true
        }

        binding.closebutton.setOnClickListener {
            dismiss()
        }
        binding.pictureButton.setOnClickListener {
            opengallery()
        }
        binding.addButton.setOnClickListener {

            var wordcount = 0
            while (wordcount < count - 1) {
                val editTextWord = binding.root.findViewById<EditText>(
                    resources.getIdentifier(
                        "$wordcount",
                        "id",
                        context.packageName
                    )
                )

                val word = editTextWord?.text.toString()
                val editTextMeaning = binding.root.findViewById<EditText>(
                    resources.getIdentifier(
                        "${wordcount + 10000}",
                        "id",
                        context.packageName
                    )
                )
                val meaning = editTextMeaning?.text.toString()

                if (word.isNotEmpty() && meaning.isNotEmpty()) {
                    listener?.onAddWord(word, meaning,false)
                    Log.d("CameraActivity", word)
                    wordcount++
                }
            }
            dismiss()
        }

        return view
    }



    private fun opengallery() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "image/*"
        startActivityForResult(intent, REQUEST_IMAGE_CAPTURE)
    }

    private fun requestCameraPermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(Manifest.permission.CAMERA),
                REQUEST_CAMERA_PERMISSION
            )
        }
    }

    private fun openCamera() {
        Intent(MediaStore.ACTION_IMAGE_CAPTURE).also { takePictureIntent ->
            takePictureIntent.resolveActivity(requireActivity().packageManager)?.also {
                photoFile = try {
                    createFile()
                } catch (ex: IOException) {
                    return
                }

                val photoURI: Uri = FileProvider.getUriForFile(
                    requireContext(), "com.example.english.fileprovider", photoFile
                )
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI)
                startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE)
            }
        }
    }

    private fun createFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val storageDir: File =
            requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES)!!
        return File.createTempFile(
            "JPEG_${timeStamp}_",
            ".jpg", storageDir
        )
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            var imageBitmap: Bitmap? = null

                val imageUri = data?.data
                if (imageUri != null) {
                    imageBitmap =
                        MediaStore.Images.Media.getBitmap(
                            requireContext().contentResolver,
                            imageUri
                        )

            }
            imageBitmap?.let {

                val recognizer = if (korean) {
                    TextRecognition.getClient(KoreanTextRecognizerOptions.Builder().build())
                } else {
                    TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
                }

                val image = InputImage.fromBitmap(imageBitmap, 0)
                recognizer.process(image)
                    .addOnSuccessListener { visionText ->
                        val extractedText = visionText.text.split("\n")



                        if (korean) {
                            count = 0
                            while (count < extractedText.size) {
                                val newEditText = EditText(requireContext())
                                newEditText.id = count+10000
                                newEditText.setTextColor(Color.parseColor("#555555"))
                                newEditText.hint = "word" + count
                                binding.LinearLayoutk.addView(newEditText)
                                newEditText.setText(extractedText[count])
                                count++
                            }
                            korean = false
                        }
                        else{
                            count = 0
                            while (count < extractedText.size) {
                                val newEditText = EditText(requireContext())
                                newEditText.id = count
                                newEditText.setTextColor(Color.parseColor("#555555"))
                                newEditText.hint = "word" + count
                                binding.LinearLayout.addView(newEditText)
                                newEditText.setText(extractedText[count])
                                count++
                            }
                        }
                    }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
