package com.showcase

import android.animation.ObjectAnimator
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.animation.doOnEnd

class CardActivity : AppCompatActivity() {

    private class Skin(val brand: String, val label: String, val c1: Int, val c2: Int, val chip: Int)

    private val skins = listOf(
        Skin("PLATINUM", "Platinum Select", 0xFF9AA5B8.toInt(), 0xFF5B6678.toInt(), 0xFF5B6678.toInt()),
        Skin("ROYAL NAVY", "Royal Navy Edition", 0xFF1D4ED8.toInt(), 0xFF0B2A6B.toInt(), 0xFF0B2A6B.toInt()),
        Skin("CRIMSON", "Crimson Prestige", 0xFFE53935.toInt(), 0xFF8E1B1B.toInt(), 0xFFC62828.toInt())
    )
    private var selected = 1

    private lateinit var holder: FrameLayout
    private lateinit var front: FrameLayout
    private lateinit var back: View
    private lateinit var tvBrand: TextView
    private lateinit var tvNum: TextView
    private lateinit var tvLabel: TextView
    private lateinit var tvExp: TextView
    private lateinit var chips: List<TextView>
    private lateinit var fNumber: InputField
    private lateinit var fLabel: InputField
    private lateinit var fDate: InputField
    private lateinit var btnDelete: TextView
    private lateinit var btnClear: TextView
    private var flipping = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_card)
        findViewById<ShowcaseHeader>(R.id.header).setup(2, "Card Showcase", "CARD UI", this)

        holder = findViewById(R.id.cardHolder)
        front = findViewById(R.id.cardFront)
        back = findViewById(R.id.cardBack)
        tvBrand = findViewById(R.id.tvBrand)
        tvNum = findViewById(R.id.tvNum)
        tvLabel = findViewById(R.id.tvLabel)
        tvExp = findViewById(R.id.tvExp)
        chips = listOf(R.id.chip0, R.id.chip1, R.id.chip2).map { findViewById<TextView>(it) }
        fNumber = findViewById(R.id.fNumber)
        fLabel = findViewById(R.id.fLabel)
        fDate = findViewById(R.id.fDate)
        btnDelete = findViewById(R.id.btnDelete)
        btnClear = findViewById(R.id.btnClear)

        holder.cameraDistance = 9000f * resources.displayMetrics.density
        front.clipToOutline = true
        back.clipToOutline = true

        for (i in chips.indices) {
            chips[i].setOnClickListener {
                selected = i
                fLabel.edit.setText(skins[i].label)
                applySkin()
            }
        }

        fNumber.edit.addTextChangedListener(simpleWatcher { updateNumber() })
        fLabel.edit.addTextChangedListener(simpleWatcher {
            val t = fLabel.text().trim()
            tvLabel.text = if (t.isEmpty()) skins[selected].label else t
        })
        fDate.edit.addTextChangedListener(simpleWatcher {
            val t = fDate.text().trim()
            tvExp.text = if (t.isEmpty()) "-- / --" else t
        })
        fDate.trailing.setOnClickListener {
            pickDate("Select date", "dd/MM/yyyy") { fDate.edit.setText(it) }
        }

        btnDelete.setOnClickListener {
            val t = fNumber.text()
            if (t.isNotEmpty()) fNumber.edit.setText(t.dropLast(1))
        }
        btnClear.setOnClickListener { fNumber.edit.setText("") }
        findViewById<View>(R.id.btnFlip).setOnClickListener { flip() }

        findViewById<View>(R.id.btnContinue).setOnClickListener {
            if (fNumber.text().length < 4) {
                Toast.makeText(this, "Enter 4-16 fictional digits", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(
                    Intent(this, PinActivity::class.java)
                        .putExtra("name", intent.getStringExtra("name") ?: "")
                )
            }
        }

        fLabel.edit.setText(skins[selected].label)
        applySkin()
        updateNumber()
        tvExp.text = "-- / --"
    }

    private fun simpleWatcher(block: () -> Unit) = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
        override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
        override fun afterTextChanged(s: Editable?) = block()
    }

    private fun applySkin() {
        val s = skins[selected]
        front.background = GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(s.c1, s.c2))
            .apply { cornerRadius = dp(22).toFloat() }
        back.background = GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(s.c2, 0xFF0A1226.toInt()))
            .apply { cornerRadius = dp(22).toFloat() }
        tvBrand.text = s.brand
        val t = fLabel.text().trim()
        tvLabel.text = if (t.isEmpty()) s.label else t

        for (i in chips.indices) {
            val c = chips[i]
            if (i == selected) {
                c.background = GradientDrawable().apply {
                    setColor(skins[i].chip)
                    cornerRadius = dp(14).toFloat()
                }
                c.setTextColor(Color.WHITE)
            } else {
                c.setBackgroundResource(R.drawable.bg_btn_soft)
                c.setTextColor(0xFF1E2A44.toInt())
            }
        }
    }

    private fun updateNumber() {
        val d = fNumber.text()
        val sb = StringBuilder()
        for (i in 0 until 16) {
            if (i > 0 && i % 4 == 0) sb.append(' ')
            sb.append(if (i < d.length) d[i] else '•')
        }
        tvNum.text = sb.toString()
        val has = d.isNotEmpty()
        for (b in listOf(btnDelete, btnClear)) {
            b.isEnabled = has
            b.alpha = if (has) 1f else 0.45f
        }
    }

    private fun flip() {
        if (flipping) return
        flipping = true
        val easing = android.view.animation.AccelerateDecelerateInterpolator()

        val outRotate = ObjectAnimator.ofFloat(holder, "rotationY", 0f, 90f)
        val outScale = ObjectAnimator.ofFloat(holder, "scaleX", 1f, 0.82f)
        val outSet = android.animation.AnimatorSet().apply {
            playTogether(outRotate, outScale)
            duration = 200
            interpolator = easing
        }

        outSet.doOnEnd {
            val showBack = front.visibility == View.VISIBLE
            front.visibility = if (showBack) View.GONE else View.VISIBLE
            back.visibility = if (showBack) View.VISIBLE else View.GONE

            val inRotate = ObjectAnimator.ofFloat(holder, "rotationY", -90f, 0f)
            val inScale = ObjectAnimator.ofFloat(holder, "scaleX", 0.82f, 1f)
            val inSet = android.animation.AnimatorSet().apply {
                playTogether(inRotate, inScale)
                duration = 200
                interpolator = easing
            }
            inSet.doOnEnd { flipping = false }
            inSet.start()
        }
        outSet.start()
    }
}
