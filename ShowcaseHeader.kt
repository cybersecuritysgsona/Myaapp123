package com.showcase

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class ShowcaseHeader @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private val content: LinearLayout

    init {
        setBackgroundResource(R.drawable.bg_header)
        clipToOutline = true
        elevation = context.dp(6).toFloat()

        val bgImage = ImageView(context).apply {
            setImageResource(R.drawable.img_header_bg)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }
        addView(bgImage, FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT))

        // subtle scrim so white text/icons stay readable over the photo
        val scrim = View(context).apply {
            setBackgroundResource(R.drawable.bg_header_scrim)
        }
        addView(scrim, FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT))

        content = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(context.dp(16), context.dp(14), context.dp(16), context.dp(16))
        }
        addView(content, FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT))

        LayoutInflater.from(context).inflate(R.layout.view_header, content, true)
    }

    fun setup(step: Int, title: String, tag: String, activity: Activity) {
        val back = content.findViewById<ImageView>(R.id.btnBack)
        back.visibility = if (step > 1) View.VISIBLE else View.GONE
        back.setOnClickListener { activity.finish() }

        val badge = content.findViewById<TextView>(R.id.badge)
        if (step == 4) {
            badge.text = "DEMO MODE"
            badge.setBackgroundResource(R.drawable.bg_badge_demo)
        } else {
            badge.text = "UNOFFICIAL DEMO"
            badge.setBackgroundResource(R.drawable.bg_badge_unofficial)
        }

        val ids = intArrayOf(R.id.seg1, R.id.seg2, R.id.seg3, R.id.seg4)
        for (i in ids.indices) {
            val bg = when {
                i + 1 < step -> R.drawable.bg_seg_done
                i + 1 == step -> R.drawable.bg_seg_active
                else -> R.drawable.bg_seg_todo
            }
            content.findViewById<View>(ids[i]).setBackgroundResource(bg)
        }
        content.findViewById<TextView>(R.id.title).text = title
        content.findViewById<TextView>(R.id.stepTag).text = "0$step / 04 • $tag"
    }
}
