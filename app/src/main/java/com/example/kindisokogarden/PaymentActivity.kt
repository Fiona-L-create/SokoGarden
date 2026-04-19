package com.example.kindisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //extract/retrieve/receive the passed data from the intent
        val name=intent.getStringExtra("product_name")
        val cost=intent.getIntExtra("product_cost",0)
        val description=intent.getStringExtra("product_description")
        val product_photo=intent.getStringExtra("product_photo")


        //find views TextViews
        val txtName=findViewById<TextView>(R.id.txt_product_name)
        val txtCost=findViewById<TextView>(R.id.txt_product_cost)
        val txtDesc=findViewById<TextView>(R.id.txt_product_description)
        val imgProduct=findViewById<ImageView>(R.id.imgProduct)

        //update the TextViews with values passed via intent
        txtName.text=name
        txtCost.text="Ksh $cost"
        txtDesc.text=description
        val imageUrl = "https://fiona.alwaysdata.net/static/images/${product_photo}"


        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(imgProduct)


        val editPhone=findViewById<EditText>(R.id.edit_phone)
        val payBtn=findViewById<Button>(R.id.pay)


        //set Onclick Listener
        payBtn.setOnClickListener {
            //api
            val api = "https://fiona.alwaysdata.net/api/make_payment"
            val phone=editPhone.text.toString().trim()
            val data= RequestParams()
            data.put("phone",phone)
            data.put("amount",cost)
            data.put("description",description)


            //helper object from ApiHelper class
            val helper= ApiHelper(applicationContext)
            helper.post(api,data)
        }
    }
}