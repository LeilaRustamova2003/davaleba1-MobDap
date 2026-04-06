package com.example.shopcar

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup each car card individually
        prepareCard(R.id.cardBmw, "BMW M3 (F80)", 38000.0, R.drawable.bmw_m3)
        prepareCard(R.id.cardMercedes, "Mercedes-Benz CLA", 46400.0, R.drawable.mercedes_cla)
        prepareCard(R.id.cardPorsche, "Porsche 911 GT3 RS", 189000.0, R.drawable.porsche_911)
        prepareCard(R.id.cardFerrari, "Ferrari 488 Spider", 260000.0, R.drawable.ferrari_488)
    }

    private fun prepareCard(viewId: Int, name: String, price: Double, image: Int) {
        val cardView = findViewById<View>(viewId)

        cardView.findViewById<TextView>(R.id.tvCarName).text = name
        cardView.findViewById<TextView>(R.id.tvCarPrice).text = "$${"%,.0f".format(price)}"
        cardView.findViewById<ImageView>(R.id.imgCar).setImageResource(image)

        cardView.setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java).apply {
                putExtra("selected_product_name", name)
                putExtra("selected_product_price", price)
                putExtra("selected_product_image", image)
            }
            startActivity(intent)
        }
    }
}