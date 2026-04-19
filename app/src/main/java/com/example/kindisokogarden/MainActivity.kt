package com.example.kindisokogarden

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
       // find our views
        val signIn=findViewById<Button>(R.id.sign_in)
        signIn.setOnClickListener {
            //Intent to signin activity
            val intent= Intent(applicationContext, Signin::class.java)
            startActivity(intent)
        }
        val signUp=findViewById<Button>(R.id.sign_up)
        signUp.setOnClickListener {
            val intent1= Intent(applicationContext, Signup::class.java)
            startActivity(intent1)
        }

        //Find Views
        val progressBar=findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview=findViewById<RecyclerView>(R.id.recyclerview)
            val url = "https://fiona.alwaysdata.net/api/get_product_details"

        //create helper object from api helper class
        val helper= ApiHelper(applicationContext)
        //access loadProducts function using the helper object
        helper.loadProducts(url,recyclerview,progressBar)

        //find the About button by use of its ID and have the intent
        val aboutButton=findViewById<Button>(R.id.aboutBtn)
        aboutButton.setOnClickListener {
            val intent2 = Intent(applicationContext, About::class.java)
            startActivity(intent2)
        }
    }
}