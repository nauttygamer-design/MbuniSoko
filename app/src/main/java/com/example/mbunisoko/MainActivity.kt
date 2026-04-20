package com.example.mbunisoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the signin and signup buttons using id
        val signupbutton = findViewById<Button>(R.id.signup)
        val signinbutton = findViewById<Button>(R.id.signin)
        val aboutbutton = findViewById<Button>(R.id.about)
        signupbutton.setOnClickListener {
//            put the explicit intent to go to signup button
            val intent = Intent(applicationContext, SignupActivity::class.java)
            startActivity(intent)
        }
        aboutbutton.setOnClickListener {
//            put the explicit intent to go to about button
            val intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }
        signinbutton.setOnClickListener {
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)
        }
//        fetch progress bar and recyclerview using id
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

//        define your api
        val api = "https://calebmbuni.alwaysdata.net/api/getproducts"
//        define your helper class and load products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerview, progressbar)




        
    }
}