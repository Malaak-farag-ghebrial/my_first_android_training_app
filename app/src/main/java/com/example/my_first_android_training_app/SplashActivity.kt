package com.example.my_first_android_training_app

import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.util.Pair
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.dynamicanimation.animation.SpringAnimation
import java.util.Timer
import java.util.TimerTask


class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        animateLogoSplashScreen()
        navigateToLogin()
    }



    private fun animateLogoSplashScreen(){
        val imageView = findViewById<android.widget.ImageView>(R.id.logo)

        imageView.post {
            SpringAnimation(imageView, SpringAnimation.TRANSLATION_Y,0f).apply {
                spring.stiffness = 200f
                spring.dampingRatio = 0.3f
                setStartValue(imageView.height.toFloat())
            }.start()
        }


    }

    private  fun navigateToLogin(){

        Handler(Looper.myLooper()!!).postDelayed({
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            val options = ActivityOptions.makeSceneTransitionAnimation(
                this@SplashActivity,
                Pair.create(findViewById(R.id.logo),"app_logo")
            )
            startActivity(intent,options.toBundle())
            finish()
        },3000)
//        val task: TimerTask = object: TimerTask(){
//            override fun run() {
//            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
//                val options = ActivityOptions.makeSceneTransitionAnimation(
//                    this@SplashActivity,
//                    Pair.create(findViewById(R.id.logo),"app_logo")
//            )
//            startActivity(intent,options.toBundle())
//            finish()
//            }
//        }
//        Timer().schedule(task,3000)
      //  val task: TimerTask  = Timer().schedule(intent,3000)
    }
}