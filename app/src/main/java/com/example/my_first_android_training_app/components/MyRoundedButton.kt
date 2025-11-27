package com.example.my_first_android_training_app.components

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.Button
import android.widget.LinearLayout
import com.example.my_first_android_training_app.R
import androidx.core.content.withStyledAttributes


class RoundedButton(context: Context, attrs: AttributeSet?) : LinearLayout(context, attrs) {


    private val button: Button
    private val backgroundDrawable = GradientDrawable()

    init {
       // background = background.mutate()
        LayoutInflater.from(context).inflate(R.layout.button_rounded,this, true)
        button = findViewById<Button>(R.id.customButton)

        context.withStyledAttributes(attrs, R.styleable.RoundedButton) {

            button.text = getString(R.styleable.RoundedButton_btnText)
            backgroundDrawable.apply {
                cornerRadius = getDimension(
                    R.styleable.RoundedButton_btnCornerRadius,
                    resources.getDimension(R.dimen.radius)
                )
                setColor(getColor(
                    R.styleable.RoundedButton_btnColor,
                    0
                ))
                setStroke(getDimension(
                        R.styleable.RoundedButton_btnBorderWidth,
                        0f
                    ).toInt(),getColor(
                        R.styleable.RoundedButton_btnBorderColor,
                        0
                    ))


            }
            button.setTextColor(getColor(
                R.styleable.RoundedButton_btnTextColor,
                resources.getColor(R.color.gray_600)
            ))
            button.background = backgroundDrawable
        }
    }

    fun getText(value: String){
        button.text = value
    }

    fun setBgColor(color: Int){
        backgroundDrawable.setColor(color)
        button.background = backgroundDrawable
    }

    fun setBorder(stroke: Int,color: Int){
        backgroundDrawable.setStroke(stroke,color)
        button.background = backgroundDrawable
    }

}
