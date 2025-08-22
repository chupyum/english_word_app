package com.list.english

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.list.english.databinding.FixBinding

class fixActivity : DialogFragment() {

    interface DialogListener {
        fun onButtonClick(name: String, mean: String, button: Int,newname:String,newmean:String)
    }


    private var listener: DialogListener? = null
    private var _binding: FixBinding? = null
    private val binding get() = _binding!!


    fun setDialogListener(listener: DialogListener) {
        this.listener = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FixBinding.inflate(inflater, container, false)
        val view = binding.root
        binding.fixbutton.setOnClickListener{
            val newname = binding.wordfix.text.toString()
            val newmean = binding.meaningfix.text.toString()
            listener?.onButtonClick("   ","   ",6,newname, newmean)
            dismiss()
        }
        return view
    }
}