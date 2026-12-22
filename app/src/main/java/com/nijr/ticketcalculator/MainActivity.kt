package com.nijr.ticketcalculator

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private lateinit var adultInput: EditText
    private lateinit var studentInput: EditText
    private lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 40, 32, 24)
        layout.setBackgroundColor(Color.rgb(245, 248, 255))

        val title = TextView(this)
        title.text = "🎟 จำหน่ายบัตร"
        title.textSize = 28f
        title.gravity = Gravity.CENTER
        title.setTextColor(Color.rgb(30, 70, 140))
        layout.addView(title)

        val info = TextView(this)
        info.text = "ระบบคำนวณรายได้จากการขายบัตร"
        info.gravity = Gravity.CENTER
        info.textSize = 16f
        layout.addView(info)

        adultInput = createInput("จำนวนบัตรผู้ใหญ่ (50 บาท/ใบ)")
        layout.addView(adultInput)

        studentInput = createInput("จำนวนบัตรนักเรียน (20 บาท/ใบ)")
        layout.addView(studentInput)

        val calculate = Button(this)
        calculate.text = "คำนวณรายได้"
        layout.addView(calculate)

        val clear = Button(this)
        clear.text = "ล้างข้อมูล"
        layout.addView(clear)

        result = TextView(this)
        result.text = "รายได้รวม: 0 บาท"
        result.textSize = 24f
        result.gravity = Gravity.CENTER
        result.setPadding(10, 35, 10, 20)
        result.setTextColor(Color.rgb(20, 70, 150))
        layout.addView(result)

        calculate.setOnClickListener {
            calculateIncome()
        }

        clear.setOnClickListener {
            adultInput.text.clear()
            studentInput.text.clear()
            result.text = "รายได้รวม: 0 บาท"
        }

        setContentView(layout)
    }

    private fun createInput(label: String): EditText {
        val input = EditText(this)
        input.hint = label
        input.inputType = 2
        input.textSize = 16f

        input.layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        return input
    }

    private fun calculateIncome() {
        result.text = "รายได้รวม: 0 บาท"

        val adultText = adultInput.text.toString().trim()
        val studentText = studentInput.text.toString().trim()

        val adult = adultText.toIntOrNull()
        val student = studentText.toIntOrNull()

        if (adult == null || student == null ||
            adult !in 1..1000 || student !in 1..1000) {

            Toast.makeText(
                this,
                "กรุณากรอกจำนวนบัตร 1-1,000 ทั้งสองช่อง",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        val total = (adult * 50) + (student * 20)

        result.text = "รายได้รวม: $total บาท"
    }
}
