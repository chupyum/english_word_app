package com.list.english

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import android.widget.Button
import android.widget.CheckBox
import android.util.Log
import android.widget.LinearLayout


class user_adapter (var context: Context, var UserList: ArrayList<user>,private var listener: OnButtonClickListener): BaseAdapter() {

    interface OnButtonClickListener {
        fun onButtonClick(name:String,mean:String,button:Int,newname:String,newmean:String)
        fun checkboxclick(name:String,mean:String,check:Boolean)
    }
    fun setDialogListener(listener: OnButtonClickListener) {
        this.listener = listener
    }
    override fun getCount(): Int {
        return UserList.size
    }

    override fun getItem(position: Int): Any {
        return UserList[position]
    }

    override fun getItemId(position: Int): Long {
        return 0
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view : View = LayoutInflater.from(context).inflate(R.layout.list_item, null)

        // RecyclerView.Adapter 또는 유사한 컨텍스트 내에서

        val nameTextView = view.findViewById<TextView>(R.id.word11)
        val gnameTextView = view.findViewById<TextView>(R.id.gword)
        val button2 = view.findViewById<Button>(R.id.button2)
        val check = view.findViewById<CheckBox>(R.id.checkBox)
        val option = view.findViewById<LinearLayout>(R.id.option)
        val button6 = view.findViewById<Button>(R.id.button6)
        val button9 = view.findViewById<Button>(R.id.button9)

        var user = UserList[position]
        option.visibility = View.GONE

        check.setOnClickListener {

            if(check.isChecked)
            {
                user.check = true
                listener?.checkboxclick(user.word,user.gword,user.check)
            }
            else
                user.check = false
            listener?.checkboxclick(user.word,user.gword,user.check)
            }
        button2.setOnClickListener {
            if(option.visibility == View.GONE)
            {
                option.visibility = View.VISIBLE
            }
            else
            {
                option.visibility = View.GONE
            }
        }
        button6.setOnClickListener{

            val name = user.word
            val mean = user.gword
            val button = 6
            listener?.onButtonClick(name,mean,button,"   ","   ")
            Log.d("로그","$name $mean")

        }
        button9.setOnClickListener{

            val name = user.word
            val mean = user.gword
            val button = 9
            listener?.onButtonClick(name,mean,button,"   ","   ")

        }



// User 객체로부터 새로운 텍스트 설정
        nameTextView.text = user.word
        gnameTextView.text = user.gword
        check.isChecked = user.check


        return view
    }

}
