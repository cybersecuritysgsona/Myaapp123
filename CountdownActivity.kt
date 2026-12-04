package com.showcase

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class CountdownActivity : AppCompatActivity() {

    private val total = 24L * 60 * 60 * 1000
    private var remaining = total - 1000
    private var running = true
    private var timer: CountDownTimer? = null

    private lateinit var ring: RingView
    private lateinit var tvTime: TextView
    private lateinit var btnPause: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_countdown)
        findViewById<ShowcaseHeader>(R.id.header).setup(4, "Visual Processing", "PROCESSING", this)

        ring = findViewById(R.id.ring)
        tvTime = findViewById(R.id.tvTime)
        btnPause = findViewById(R.id.btnPause)

        val name = (intent.getStringExtra("name") ?: "").trim()
        findViewById<TextView>(R.id.tvName).text = if (name.isEmpty()) "DEMO USER" else name.uppercase(Locale.getDefault())

        btnPause.setOnClickListener {
            running = !running
            if (running) start() else timer?.cancel()
            updatePauseUi()
        }
        findViewById<TextView>(R.id.btnReset).setOnClickListener {
            timer?.cancel()
            remaining = total - 1000
            render()
            if (running) start()
        }
        findViewById<android.view.View>(R.id.btnRestart).setOnClickListener {
            val i = Intent(this, ProfileActivity::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(i)
            finish()
        }

        render()
        updatePauseUi()
        start()
    }

    private fun start() {
        timer?.cancel()
        timer = object : CountDownTimer(remaining, 1000) {
            override fun onTick(ms: Long) {
                remaining = ms
                render()
            }
            override fun onFinish() {
                remaining = 0
                render()
            }
        }.start()
    }

    private fun render() {
        val h = remaining / 3600000
        val m = (remaining / 60000) % 60
        val s = (remaining / 1000) % 60
        tvTime.text = String.format(Locale.US, "%02d:%02d:%02d", h, m, s)
        ring.progress = remaining.toFloat() / total.toFloat()
    }

    private fun updatePauseUi() {
        btnPause.text = if (running) "Pause" else "Resume"
        btnPause.setCompoundDrawablesWithIntrinsicBounds(
            if (running) R.drawable.ic_pause else R.drawable.ic_play, 0, 0, 0
        )
    }

    override fun onDestroy() {
        timer?.cancel()
        super.onDestroy()
    }
}
