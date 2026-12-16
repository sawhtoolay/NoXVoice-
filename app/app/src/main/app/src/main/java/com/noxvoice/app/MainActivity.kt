
package com.noxvoice.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(15, 15, 18)
    private val panel = Color.rgb(29, 29, 35)
    private val accent = Color.rgb(176, 35, 45)

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 30, 22, 24)
        }

        scroll.addView(layout)
        setContentView(scroll)

        val title = TextView(this).apply {
            text = "NoX Voice"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        layout.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "မြန်မာ AI Voice Generator"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 6, 0, 24)
        }

        layout.addView(subtitle, matchWrap())

        label(layout, "ဇာတ်ကြောင်းစာသား")

        val input = EditText(this).apply {
            hint = "ဖတ်စေချင်တဲ့ မြန်မာစာကို ဒီမှာရေးပါ..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 16f
            gravity = Gravity.TOP
            minLines = 6
            setPadding(14, 14, 14, 14)
            setBackgroundColor(panel)
        }

        layout.addView(
            input,
            LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT)
        )

        label(layout, "အသံပုံစံ")

        val voices = arrayOf(
            "Deep Male Voice",
            "Normal Male Voice",
            "Cinematic Male Voice",
            "Natural Male Voice"
        )

        val spinner = Spinner(this)
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            voices
        )

        layout.addView(spinner, matchWrap())

        val generate = Button(this).apply {
            text = "အသံထုတ်မယ်"
            setTextColor(Color.WHITE)
            setBackgroundColor(accent)
            textSize = 16f
        }

        val buttonParams = matchWrap()
        buttonParams.topMargin = 22
        layout.addView(generate, buttonParams)

        status = TextView(this).apply {
            text = "အဆင်သင့်"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(2, 18, 2, 8)
        }

        layout.addView(status, matchWrap())

        generate.setOnClickListener {
            val text = input.text.toString().trim()

            if (text.isEmpty()) {
                status.text = "စာသားအရင်ထည့်ပါ။"
            } else {
                status.text =
                    "ရွေးထားသောအသံ: ${spinner.selectedItem}\n" +
                    "TTS Server မချိတ်ဆက်ရသေးပါ။"
            }
        }
    }

    private fun label(parent: LinearLayout, value: String) {
        val view = TextView(this).apply {
            text = value
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, 18, 0, 8)
        }

        parent.addView(view, matchWrap())
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
