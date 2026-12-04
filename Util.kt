package com.showcase

import android.content.Context
import android.util.TypedValue
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

fun Context.dp(v: Int): Int =
    TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), resources.displayMetrics).toInt()

fun AppCompatActivity.pickDate(title: String, pattern: String, onPicked: (String) -> Unit) {
    val picker = MaterialDatePicker.Builder.datePicker().setTitleText(title).build()
    picker.addOnPositiveButtonClickListener { millis ->
        val f = SimpleDateFormat(pattern, Locale.US)
        f.timeZone = TimeZone.getTimeZone("UTC")
        onPicked(f.format(Date(millis)))
    }
    picker.show(supportFragmentManager, "date_picker")
}
