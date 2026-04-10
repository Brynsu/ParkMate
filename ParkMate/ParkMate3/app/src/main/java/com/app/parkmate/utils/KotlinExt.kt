package com.app.parkmate.utils

import android.app.Activity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

fun Activity.getEditTextValue(id: Int): String{
    return(findViewById<EditText>(id)).text.toString()
}

fun Activity.getButtonValue(id: Int): String{
    return(findViewById<Button>(id).text.toString())
}

fun Activity.toast(message: String){
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}