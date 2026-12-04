package com.showcase

import android.content.Context
import android.text.Editable
import android.text.InputFilter
import android.text.InputType
import android.text.TextWatcher
import android.text.method.DigitsKeyListener
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class InputField @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {

    val edit: EditText
    val trailing: ImageView
    private val box: View
    private val clearBtn: ImageView
    private var hasTrailing = false

    init {
        orientation = VERTICAL
        isSaveEnabled = false
        isSaveFromParentEnabled = false
        LayoutInflater.from(context).inflate(R.layout.view_input_field, this, true)
        box = findViewById(R.id.box)
        edit = findViewById(R.id.edit)
        trailing = findViewById(R.id.trailing)
        clearBtn = findViewById(R.id.clear)
        edit.isSaveEnabled = false
        val icon = findViewById<ImageView>(R.id.icon)

        val a = context.obtainStyledAttributes(attrs, R.styleable.InputField)
        findViewById<TextView>(R.id.label).text = a.getString(R.styleable.InputField_fieldLabel)
        edit.hint = a.getString(R.styleable.InputField_fieldHint)

        val ic = a.getResourceId(R.styleable.InputField_fieldIcon, 0)
        if (ic != 0) icon.setImageResource(ic) else icon.visibility = View.GONE

        val tr = a.getResourceId(R.styleable.InputField_fieldTrailing, 0)
        if (tr != 0) {
            hasTrailing = true
            trailing.setImageResource(tr)
            trailing.visibility = View.VISIBLE
        }

        when (a.getInt(R.styleable.InputField_fieldKind, 0)) {
            1 -> edit.inputType = InputType.TYPE_CLASS_NUMBER
            2 -> edit.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_WORDS
            else -> edit.inputType = InputType.TYPE_CLASS_TEXT
        }
        val allowed = a.getString(R.styleable.InputField_fieldAllowed)
        if (allowed != null) edit.keyListener = DigitsKeyListener.getInstance(allowed)
        val max = a.getInt(R.styleable.InputField_fieldMaxLen, -1)
        if (max > 0) edit.filters = arrayOf<InputFilter>(InputFilter.LengthFilter(max))
        a.recycle()

        edit.setOnFocusChangeListener { _, focused ->
            box.setBackgroundResource(if (focused) R.drawable.bg_field_focus else R.drawable.bg_field)
        }
        clearBtn.setOnClickListener { edit.setText("") }
        edit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
            override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val show = !hasTrailing && !s.isNullOrEmpty()
                clearBtn.visibility = if (show) View.VISIBLE else View.GONE
            }
        })
    }

    fun text(): String = edit.text.toString()
}
