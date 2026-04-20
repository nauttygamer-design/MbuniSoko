package com.example.mbunisoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//
//        find the two edit texts and one button by use of their ids
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signinbtn = findViewById<Button>(R.id.signin)
        signinbtn.setOnClickListener {
//==================>specify the url endpoint<=============================================
            val api = "http://higgs.alwaysdata.net/api/signin"
//==============>create a request params that will take in your 2 inputs as a bundle
            val data = RequestParams()
//===============> insert the two details in form of key value pairs
            data.put("email", email.text.toString())
            data.put("password", password.text.toString())
//
//            import the helper class
            val helper = ApiHelper(applicationContext)
// access the function post_login inside the helper class
            helper.post_login(api, data)

        }
    }
}