package com.example.shopcar

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    private var priceAfterDiscount: Double = 0.0
    private var useExpressShipping: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // Retrieve intent data
        val name = intent.getStringExtra("selected_product_name") ?: ""
        val initialPrice = intent.getDoubleExtra("selected_product_price", 0.0)
        val imageRes = intent.getIntExtra("selected_product_image", 0)

        // Apply 5% discount immediately as per design
        priceAfterDiscount = initialPrice * 0.95

        // UI Binding
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val btnPay = findViewById<Button>(R.id.btnPay)
        val rbStandard = findViewById<RadioButton>(R.id.rbStandard)
        val rbExpress = findViewById<RadioButton>(R.id.rbExpress)

        // Set item details
        findViewById<TextView>(R.id.tvSelectedName).text = name
        findViewById<ImageView>(R.id.imgSelectedCar).setImageResource(imageRes)
        findViewById<TextView>(R.id.tvDiscountedPrice).text = "$${"%,.0f".format(priceAfterDiscount)}"

        // Shipping logic
        findViewById<LinearLayout>(R.id.optionStandard).setOnClickListener {
            useExpressShipping = false
            updateUI(tvTotal, rbStandard, rbExpress)
        }

        findViewById<LinearLayout>(R.id.optionExpress).setOnClickListener {
            useExpressShipping = true
            updateUI(tvTotal, rbStandard, rbExpress)
        }

        btnPay.setOnClickListener {
            startActivity(Intent(this, DoneActivity::class.java))
        }

        updateUI(tvTotal, rbStandard, rbExpress)
    }

    private fun updateUI(totalView: TextView, std: RadioButton, exp: RadioButton) {
        val shippingFee = if (useExpressShipping) 1700.0 else 0.0
        val finalAmount = priceAfterDiscount + shippingFee

        std.isChecked = !useExpressShipping
        exp.isChecked = useExpressShipping

        totalView.text = "Total $${"%,.0f".format(finalAmount)}"
    }
}