package com.example.my_first_android_training_app.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.LinearLayout
import com.example.my_first_android_training_app.R
import androidx.core.content.withStyledAttributes

class RoundedInput(context: Context, attrs: AttributeSet?) : LinearLayout(context, attrs) {

     private var editText: EditText

    init {
        LayoutInflater.from(context).inflate(R.layout.input_field_rounded, this, true)

        editText = findViewById<EditText>(R.id.customEditText)

        context.withStyledAttributes(attrs, R.styleable.RoundedInputField) {

            editText.hint = getString(R.styleable.RoundedInputField_hintText)

        }
    }

    fun getText(): String = editText.text.toString()

    fun setText(value: String) {
        editText.setText(value)
    }

    fun setHint(value: String) {
        editText.hint = value
    }
}
